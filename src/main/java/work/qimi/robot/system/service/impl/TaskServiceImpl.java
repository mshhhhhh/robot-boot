package work.qimi.robot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.TaskMapper;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.entity.ProjectNode;
import work.qimi.robot.system.model.entity.Task;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.MyTaskPageVo;
import work.qimi.robot.system.service.ProjectNodeService;
import work.qimi.robot.system.service.ProjectService;
import work.qimi.robot.system.service.TaskService;

import java.time.LocalDateTime;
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
    private ProjectService projectService;
    @Autowired
    private ProjectNodeService projectNodeService;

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
    public Boolean startTask(String taskId, Integer flag) {
        Task task = this.getById(taskId);
        if (task == null) {
            return false;
        }
        // 开始
        if (flag == 0) {
            task.setActualStartTime(LocalDateTime.now());
            task.setStatus(1);
        }
        // 完成
        else if (flag == 1) {
            task.setFinishTime(LocalDateTime.now());
            task.setStatus(2);

        } else {
            return false;
        }
        return this.updateById(task);
    }
}

