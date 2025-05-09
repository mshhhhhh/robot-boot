package work.qimi.robot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.common.utils.SendMessageUtils;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.TaskMapper;
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.GiveTaskForm;
import work.qimi.robot.system.model.query.CaptainTaskPageQuery;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.CaptainTaskPageVo;
import work.qimi.robot.system.model.vo.MyTaskPageVo;
import work.qimi.robot.system.service.ProjectNodeService;
import work.qimi.robot.system.service.ProjectService;
import work.qimi.robot.system.service.TaskService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * (Task)表服务实现类
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:44
 */
@Service("taskService")
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements TaskService {

    @Autowired
    @Lazy
    private ProjectService projectService;
    @Autowired
    private ProjectNodeService projectNodeService;
    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private ConverterUtil converterUtil;
    @Autowired
    private SendMessageUtils sendMessageUtils;

    /**
     * 获取我的任务分页信息
     *
     * @param query 分页信息
     * @return 我的任务分页信息
     */
    @Override
    public IPage<MyTaskPageVo> getMyTaskPageInfo(MyTaskPageQuery query) {
        Page<Task> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getName() != null, Task::getName, query.getName());
        wrapper.eq(query.getProjectId() != null, Task::getProjectId, query.getProjectId());
        // 只获取当前登录用户的任务
        wrapper.eq(Task::getUserId, SecurityUtils.getUserId());
        wrapper.orderByDesc(Task::getCreateTime);

        Page<Task> taskPage = this.page(page, wrapper);

        if (taskPage.getTotal() == 0) {
            return new Page<>();
        }

        List<Task> tasks = taskPage.getRecords();

        Set<Long> projectIds = tasks.stream().map(Task::getProjectId).collect(Collectors.toSet());
        Set<Long> nodeIds = tasks.stream().map(Task::getNodeId).collect(Collectors.toSet());

        List<Project> projects = projectService.listByIds(projectIds);
        Map<Long, String> projectMap = projects.stream().collect(Collectors.toMap(Project::getId, Project::getName));
        List<ProjectNode> projectNodes = projectNodeService.listByIds(nodeIds);
        Map<Long, String> nodeMap = projectNodes.stream().collect(Collectors.toMap(ProjectNode::getId, ProjectNode::getName));

        List<MyTaskPageVo> myTaskPageVos = tasks.stream().map(item -> {
            MyTaskPageVo myTaskPageVo = new MyTaskPageVo();
            BeanUtil.copyProperties(item, myTaskPageVo);
            myTaskPageVo.setProjectName(projectMap.get(item.getProjectId()));
            myTaskPageVo.setNodeName(nodeMap.get(item.getNodeId()));

            return myTaskPageVo;
        }).toList();


        return new Page<MyTaskPageVo>(taskPage.getCurrent(), taskPage.getSize(), taskPage.getTotal()).setRecords(myTaskPageVos);
    }

    /**
     * 点击开始任务的按钮
     *
     * @param taskId 任务id
     * @return 是否成功
     */
    @Override
    @Transactional
    public Boolean startTask(String taskId, Integer flag) {
        Task task = this.getById(taskId);
        if (task == null) {
            return false;
        }
        // 开始
        if (flag == 0) {
            task.setActualStartTime(LocalDateTime.now());
            task.setStatus(1);
            return this.updateById(task);
        }
        // 完成
        else if (flag == 1) {
            task.setFinishTime(LocalDateTime.now());
            task.setStatus(2);
            this.updateById(task);

            // todo 如果是完成任务的话,需要判断此任务是否是此节点的最后一个任务,如果是的话,则更新节点状态为已完成,并将当前节点移到下一个节点上
            List<Task> taskList = this.list(new LambdaQueryWrapper<Task>().eq(Task::getNodeId, task.getNodeId()));
            for (Task t : taskList) {
                if (t.getStatus() != 2) {
                    return true;
                }
            }

            // 所有任务已完成
            ProjectNode projectNode = projectNodeService.getById(task.getNodeId());
            projectNode.setCurrentNode(0);
            projectNodeService.updateById(projectNode);

            ProjectNode one = projectNodeService.getOne(new LambdaQueryWrapper<ProjectNode>()
                    .eq(ProjectNode::getProjectId, projectNode.getProjectId())
                    .eq(ProjectNode::getSort, projectNode.getSort() + 1));

            if (one != null) {
                one.setCurrentNode(1);
                projectNodeService.updateById(one);
            }
            // 如果one为空,则证明没有下一个节点了

            return true;

        } else {
            return false;
        }

    }

    /**
     * 获取队长已分配任务分页信息
     *
     * @param query 分页信息
     * @return 队长已分配任务分页信息
     */
    @Override
    public IPage<CaptainTaskPageVo> getCaptainTaskPageInfo(CaptainTaskPageQuery query) {
        // 获取我担任队长的项目
        List<Project> myProjects = projectService.list(new LambdaQueryWrapper<Project>().eq(Project::getCaptainId, SecurityUtils.getUserId()));
        if (myProjects.isEmpty()) {
            return new Page<>();
        }
        Set<Long> myProjectIds = myProjects.stream().map(item -> item.getId()).collect(Collectors.toSet());

        Page<Task> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getName() != null, Task::getName, query.getName());
        wrapper.eq(query.getProjectId() != null, Task::getProjectId, query.getProjectId());
        // 获取当前用户的任务
        wrapper.eq(Task::getUserId, SecurityUtils.getUserId());
        // 我担任队长的项目
        wrapper.in(Task::getProjectId, myProjectIds);
        wrapper.orderByDesc(Task::getCreateTime);


        Page<Task> taskPage = this.page(page, wrapper);

        if (taskPage.getTotal() == 0) {
            return new Page<>();
        }

        List<Task> tasks = taskPage.getRecords();

        Set<Long> projectIds = tasks.stream().map(Task::getProjectId).collect(Collectors.toSet());
        Set<Long> nodeIds = tasks.stream().map(Task::getNodeId).collect(Collectors.toSet());
        Set<Long> studentIds = tasks.stream().map(Task::getUserId).collect(Collectors.toSet());


        List<Project> projects = projectService.listByIds(projectIds);
        Map<Long, String> projectMap = projects.stream().collect(Collectors.toMap(Project::getId, Project::getName));
        List<ProjectNode> projectNodes = projectNodeService.listByIds(nodeIds);
        Map<Long, String> nodeMap = projectNodes.stream().collect(Collectors.toMap(ProjectNode::getId, ProjectNode::getName));
        List<User> users = userService.listByIds(studentIds);
        Map<Long, String> userMap = users.stream().collect(Collectors.toMap(User::getId, User::getName));

        List<CaptainTaskPageVo> captainTaskPageVos = tasks.stream().map(item -> {
            CaptainTaskPageVo captainTaskPageVo = new CaptainTaskPageVo();
            BeanUtil.copyProperties(item, captainTaskPageVo);
            captainTaskPageVo.setProjectName(projectMap.get(item.getProjectId()));
            captainTaskPageVo.setNodeName(nodeMap.get(item.getNodeId()));
            // 设置分配给谁
            captainTaskPageVo.setStudentName(userMap.get(item.getUserId()));
            return captainTaskPageVo;
        }).toList();

        return new Page<CaptainTaskPageVo>(taskPage.getCurrent(), taskPage.getSize(), taskPage.getTotal()).setRecords(captainTaskPageVos);
    }

    /**
     * 分配任务
     *
     * @param form 分配任务信息
     * @return
     */
    @Override
    public boolean giveTask(GiveTaskForm form) {
        Task task = converterUtil.convert(form, Task.class);
        Project project = projectService.getById(form.getProjectId());
        task.setStatus(0);
        task.setUserId(form.getStudentId());

        // 发通知
        sendMessageUtils.sendNotice(form.getStudentId(), "分配任务通知",
                project.getName() + "项目的队长给您分配了任务,请尽快完成!");
        return this.save(task);
    }

    /**
     * 修改任务
     *
     * @param form 修改任务信息
     * @return
     */
    @Override
    public boolean updateTask(GiveTaskForm form) {
        Task oldTask = this.getById(form.getTaskId());
        Task task = converterUtil.convert(form, Task.class);
        BeanUtil.copyProperties(task, oldTask);
        return this.updateById(oldTask);
    }

    /**
     * 删除任务
     *
     * @param taskId 任务id
     * @return
     */
    @Override
    public boolean deleteTask(String taskId) {
        if (StrUtil.isNotBlank(taskId)) {
            return this.removeById(taskId);
        }
        return false;
    }

    /**
     * 学生首页获取我的任务数量
     *
     * @return
     */
    @Override
    public Integer getMyTaskNum() {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getUserId, SecurityUtils.getUserId());
        return Math.toIntExact(this.count(wrapper));
    }

    /**
     * 学生首页已完成的任务数与未完成的任务数量饼图
     *
     * @return map
     */
    @Override
    public Map<String, Integer> getPie() {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getUserId, SecurityUtils.getUserId());
        List<Task> taskList = this.list(wrapper);

        int notStart = 0;
        int completing = 0;
        int completed = 0;

        if (taskList == null || taskList.isEmpty()) {
            Map<String, Integer> result = new HashMap<>();
            result.put("notStart", notStart);
            result.put("completing", completing);
            result.put("completed", completed);
            return result;
        }


        for (Task task : taskList) {
            if (task.getStatus() == 0) {
                notStart++;
            } else if (task.getStatus() == 1) {
                completing++;
            } else if (task.getStatus() == 2) {
                completed++;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("notStart", notStart);
        result.put("completing", completing);
        result.put("completed", completed);
        return result;
    }
}

