package work.qimi.robot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.mapper.ProjectMapper;
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectNodeVo;
import work.qimi.robot.system.model.vo.ProjectPageVo;
import work.qimi.robot.system.model.vo.TaskVo;
import work.qimi.robot.system.model.vo.UserProjectVo;
import work.qimi.robot.system.service.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * (Project)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectMapper, Project> implements ProjectService {
    @Autowired
    private ConverterUtil converterUtil;
    @Autowired
    private UserService userService;
    @Autowired
    private ProjectNodeService projectNodeService;
    @Autowired
    private UserProjectService userProjectService;
    @Autowired
    private TaskService taskService;

    @Override
    public IPage<ProjectPageVo> getProjectPageList(ProjectPageQuery query) {
        Page<Project> projectPage = new Page<>(query.getPageNum(), query.getPageSize());

        return this.getBaseMapper().getProjectPageList(projectPage, query);
    }

    /**
     * 获取项目表单数据
     * @param projectId 项目id
     * @return 项目表单数据
     */
    @Override
    public ProjectForm getProjectFormData(Long projectId) {
        // 获取传入的项目信息
        Project project = this.getById(projectId);
        ProjectForm projectForm = new ProjectForm();
        BeanUtil.copyProperties(project, projectForm);

        // 教师id
        Long teacherId = project.getTeacherId();
        User teacher = userService.getById(teacherId);
        projectForm.setTeacherName(teacher.getName());

        // 队长id
        Long captainId = project.getCaptainId();
        if (captainId != null) {
            User captain = userService.getById(captainId);
            projectForm.setCaptainName(captain.getName());
        }

        // 项目节点
        LambdaQueryWrapper<ProjectNode> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectNode::getProjectId, projectId);
        List<ProjectNode> nodeList = projectNodeService.list(wrapper);
        List<ProjectNodeVo> projectNodeVos = converterUtil.convertList(nodeList, ProjectNodeVo.class);
        projectForm.setProjectNodes(projectNodeVos);

        // 项目成员
        LambdaQueryWrapper<UserProject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserProject::getProjectId, projectId);
        List<UserProject> userProjectList = userProjectService.list(queryWrapper);
        List<Long> userList = userProjectList.stream().map(UserProject::getUserId).collect(Collectors.toCollection(ArrayList::new));
        // 移除教师
        userList.remove(teacherId);
        if (userList.isEmpty()) {
            return projectForm;
        }
        List<User> users = userService.listByIds(userList);

        // 各个成员的任务
        LambdaQueryWrapper<Task> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Task::getProjectId, projectId);
        lambdaQueryWrapper.in(Task::getUserId, userList);
        List<Task> tasks = taskService.list(lambdaQueryWrapper);
        // 如果任务列表为空直接返回成员
        if (tasks.isEmpty()){
            List<UserProjectVo> userProjectVos = converterUtil.convertList(users, UserProjectVo.class);
            projectForm.setUsers(userProjectVos);
            return projectForm;
        }
        // 用户id对应任务集合
        Map<Long, List<TaskVo>> map = tasks.stream()
                .collect(Collectors.groupingBy(
                        // 先按 userId 分组
                        Task::getUserId,
                        Collectors.mapping(task -> {
                            TaskVo taskVo = new TaskVo();
                            BeanUtil.copyProperties(task, taskVo);
                            return taskVo;
                        }, Collectors.toList())
                ));


        List<UserProjectVo> list = users.stream().map(user -> {
            UserProjectVo vo = new UserProjectVo();
            BeanUtil.copyProperties(user, vo);
            vo.setTasks(map.get(user.getId()));
            return vo;
        }).toList();

        projectForm.setUsers(list);

        return projectForm;
    }

    /**
     * 更新项目表单数据
     *
     * @param projectForm 表单数据
     * @return 是否更新成功
     */
    @Override
    public boolean updateProject(ProjectForm projectForm) {
        // form -> entity
        Project entity = converterUtil.convert(projectForm, Project.class);

        // 修改项目
        return this.updateById(entity);
    }

    /**
     * 删除项目
     *
     * @param idsStr 项目id字符串
     * @return 是否删除成功
     */
    @Override
    public boolean deleteProjects(String idsStr) {
        // todo 判断是否处于未开始状态
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的数据为空");
        // 逻辑删除
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return this.removeByIds(ids);
    }
}

