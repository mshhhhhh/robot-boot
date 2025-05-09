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
import org.springframework.transaction.annotation.Transactional;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.common.utils.SendMessageUtils;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.ProjectMapper;
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.form.StartProjectForm;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.*;
import work.qimi.robot.system.service.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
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
    private UserRoleService userRoleService;
    @Autowired
    private UserProjectService userProjectService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private SendMessageUtils sendMessageUtils;

    @Override
    public IPage<ProjectPageVo> getProjectPageList(ProjectPageQuery query) {

        Page<Project> projectPage = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(query.getTeacherId() != null, Project::getTeacherId, query.getTeacherId());
        wrapper.like(query.getName() != null, Project::getName, query.getName());
        wrapper.eq(query.getStatus() != null, Project::getStatus, query.getStatus());
        wrapper.orderByDesc(Project::getCreateTime);

        IPage<Project> page = this.page(projectPage, wrapper);

        // 如果没有数据直接返回
        if (page.getTotal() == 0) {
            return new Page<>();
        }

        List<Project> projectList = page.getRecords();

        // 获取项目id对应项目进度(节点)map
        List<Long> projectIds = projectList.stream().map(Project::getId).toList();
        List<ProjectNode> userProjects = projectNodeService.list(new LambdaQueryWrapper<ProjectNode>().in(ProjectNode::getProjectId, projectIds));
        Map<Long, List<ProjectNode>> map = userProjects.stream().collect(Collectors.groupingBy(ProjectNode::getProjectId));

        // 获取教师id对应教师姓名map
        List<Long> teacherIds = projectList.stream().map(Project::getTeacherId).toList();
        List<User> users = userService.listByIds(teacherIds);
        Map<Long, String> teacherMap = users.stream().collect(Collectors.toMap(User::getId, User::getName));

        // 对象转换
        List<ProjectPageVo> list = projectList.stream().map(project -> {
            ProjectPageVo projectPageVo = new ProjectPageVo();
            BeanUtil.copyProperties(project, projectPageVo);

            // 补全项目信息
            projectPageVo.setTeacherName(teacherMap.get(project.getTeacherId()));
            List<ProjectNode> projectNodes = map.get(project.getId());
            if (projectNodes == null || projectNodes.isEmpty()) {
                projectPageVo.setProcess(0F);
            } else {
                List<ProjectNode> nodeList = projectNodes.stream().filter(projectNode -> projectNode.getCurrentNode() == 1).toList();
                if (nodeList.isEmpty()) {
                    // 如果没有当前节点为1的节点,证明所有都已完成
                    projectPageVo.setProcess(100F);
                } else {
                    float sort = nodeList.get(0).getSort();
                    float percent = (sort - 1) / projectNodes.size();
                    projectPageVo.setProcess(percent * 100);
                }

            }

            return projectPageVo;
        }).toList();

        return new Page<ProjectPageVo>(query.getPageNum(), query.getPageSize(), page.getTotal()).setRecords(list);
    }

    /**
     * 获取项目表单数据
     *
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
        if (tasks.isEmpty()) {
            List<UserProjectVo> userProjectVos = converterUtil.convertList(users, UserProjectVo.class);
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
    @Transactional
    public boolean deleteProjects(String idsStr) {
        // 判断是否处于未开始状态,还要删除节点,删除任务
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的数据为空");
        // 逻辑删除,项目id列表
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());

        List<Project> projects = this.listByIds(ids);
        projects.forEach(project -> {
            if (project.getStatus() != 0) {
                throw new BusinessException("项目已开始,无法删除");
            }
        });

        // 删除项目节点
        projectNodeService.remove(new LambdaQueryWrapper<ProjectNode>().in(ProjectNode::getProjectId, ids));

        // 删除项目任务
        taskService.remove(new LambdaQueryWrapper<Task>().in(Task::getProjectId, ids));

        // 最后删除项目
        return this.removeByIds(ids);
    }

    /**
     * 获取教师总数,项目总数,项目成员总数,归档项目占总项目比例
     *
     * @return 项目总数等
     */
    @Override
    public Map<String, Integer> getTotal() {
        // 教师数量
        List<UserRole> list = userRoleService.list(new LambdaQueryWrapper<UserRole>().eq(UserRole::getRoleId, 2));

        int teachers = 0;
        if (!list.isEmpty()) {
            teachers = list.size();
        }


        // 项目成员数量
        List<UserProject> userProjectList = userProjectService.list();
        int persons = 0;

        if (!userProjectList.isEmpty()) {
            persons = userProjectList.stream().map(UserProject::getUserId).collect(Collectors.toSet()).size();
        }


        // 项目总数
        List<Project> projectList = this.list();
        int projectNums = 0;

        // 归档项目数量
        int archivedNums = 0;

        if (!projectList.isEmpty()) {
            projectNums = projectList.size();
            archivedNums = projectList.stream().filter(item -> item.getStatus() == 2).toList().size();
        }

        HashMap<String, Integer> map = new HashMap<>();
        map.put("teachers", teachers);
        map.put("persons", persons);
        map.put("projectNums", projectNums);
        map.put("archivedNums", archivedNums);


        return map;
    }

    /**
     * 获取项目成员信息
     *
     * @param projectId 项目id
     * @return 项目成员信息
     */
    @Override
    public List<UserProjectListVo> getUserListData(Long projectId) {
        List<UserProject> userProjectList = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getProjectId, projectId));
        if (userProjectList.isEmpty()) {
            return List.of();
        }

        // 成员id
        List<Long> userIds = userProjectList.stream().map(UserProject::getUserId).toList();

        List<User> users = userService.listByIds(userIds);

        List<UserProjectListVo> vos = converterUtil.convertList(users, UserProjectListVo.class);

        Project project = this.getById(projectId);
        // 设置是否是队长
        for (UserProjectListVo vo : vos) {
            if (vo.getId().equals(project.getId())) {
                vo.setIsCaptain(true);
            }
        }
        return vos;

    }

    /**
     * 新增项目
     *
     * @param projectForm 项目表单
     * @return 是否新增成功
     */
    @Override
    public boolean saveProject(ProjectForm projectForm) {
        // 实体转换 form->entity
        Project entity = converterUtil.convert(projectForm, Project.class);
        entity.setTeacherId(SecurityUtils.getUserId());
        entity.setStatus(0);
        return this.save(entity);

//        List<ProjectNodeVo> projectNodeVos = projectForm.getProjectNodes();

        // 项目节点列表
//        List<ProjectNode> projectNodes = converterUtil.convertList(projectNodeVos, ProjectNode.class);
//        projectNodes.forEach(item -> {
//            item.setProjectId(entity.getId());
//        });
//
//        for (ProjectNode projectNode : projectNodes) {
//            if (projectNode.getSort() == 1) {
//                projectNode.setCurrentNode(1);
//                break;
//            }
//        }
//         projectNodeService.saveBatch(projectNodes);
    }

    /**
     * 设置队长
     *
     * @param projectId 项目id
     * @param userId    用户id
     * @return 是否成功
     */
    @Override
    public boolean setCaptain(Long projectId, Long userId) {
        Project project = this.getById(projectId);

        // 移除原队长
        userRoleService.remove(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, project.getCaptainId()).eq(UserRole::getRoleId, 3L));

        project.setCaptainId(userId);

        // 发消息给队长
        sendMessageUtils.sendNotice(userId, "您被设置为队长!", "您的指导教师将您设置为" + project.getName() + "项目的队长");

        // 给此用户加角色
        List<UserRole> userRoleList = userRoleService.list(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, userId).eq(UserRole::getRoleId, 3L));
        if (userRoleList.isEmpty()) {
            userRoleService.save(new UserRole(userId, 3L));
        }


        return this.updateById(project);
    }

    /**
     * 项目下拉列表
     *
     * @return 项目下拉列表
     */
    @Override
    public List<Option<Long>> listProjectOptions() {
        return this.list().stream().map(item -> new Option<>(item.getId(), item.getName())).toList();

    }

    /**
     * 获取管理员首页每日增加的项目数量折线图/柱状图
     *
     * @param days 天数
     * @return
     */
    @Override
    public List<Map<String, Object>> getEcharts(int days) {
        LocalDate today = LocalDate.now();
        LocalDate startDate = today.minusDays(days - 1);
        LocalDateTime startDateTime = startDate.atStartOfDay();

        // 一次性查出需要时间段内所有的 Project
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(Project::getCreateTime, startDateTime);
        List<Project> projects = this.list(wrapper);

        // 初始化每天的计数器
        Map<String, Integer> dateCountMap = new LinkedHashMap<>();
        for (int i = 0; i < days; i++) {
            LocalDate date = startDate.plusDays(i);
            dateCountMap.put(date.toString(), 0);
        }

        // 遍历所有项目，根据日期归类
        for (Project project : projects) {
            LocalDate createDate = project.getCreateTime().toLocalDate();
            String dateStr = createDate.toString();
            if (dateCountMap.containsKey(dateStr)) {
                dateCountMap.put(dateStr, dateCountMap.get(dateStr) + 1);
            }
        }

        // 组装返回
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : dateCountMap.entrySet()) {
            Map<String, Object> map = new HashMap<>();
            map.put("date", entry.getKey());
            map.put("count", entry.getValue());
            result.add(map);
        }

        return result;
    }

    /**
     * 教师首页获取我的项目数量
     *
     * @return
     */
    @Override
    public Integer getTeacherProject() {
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Project::getTeacherId, SecurityUtils.getUserId());
        return Math.toIntExact(this.count(wrapper));
    }

    /**
     * 学生首页获取我参与过的项目数量
     *
     * @return 数量
     */
    @Override
    public Integer getStudentProject() {
        LambdaQueryWrapper<UserProject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserProject::getUserId, SecurityUtils.getUserId());
        return Math.toIntExact(userProjectService.count(queryWrapper));
    }

    /**
     * 归档项目
     *
     * @param projectId 项目id
     * @return 是否成功
     */
    @Override
    public boolean archiveProject(String projectId) {
        Project project = this.getById(projectId);
        project.setStatus(2);
        return this.updateById(project);
    }

    /**
     * 启动项目
     *
     * @param projectId 项目id
     * @return 是否成功
     */
    @Override
    @Transactional
    public boolean startProject(Long projectId, StartProjectForm startProjectForm) {
        Project project = this.getById(projectId);
        project.setStatus(1);
        this.updateById(project);

        List<ProjectNodeVo> projectNodeVos = startProjectForm.getProjectNodes();

        // 项目节点列表
        List<ProjectNode> projectNodes = converterUtil.convertList(projectNodeVos, ProjectNode.class);
        projectNodes.forEach(item -> {
            item.setProjectId(projectId);
        });

        for (ProjectNode projectNode : projectNodes) {
            if (projectNode.getSort() == 1) {
                projectNode.setCurrentNode(1);
                break;
            }
        }

        return projectNodeService.saveBatch(projectNodes);
    }

    /**
     * 教师查看某个项目下的某个成员的具体任务
     *
     * @param projectId 项目id
     * @param studentId 学生id
     * @return 任务列表
     */
    @Override
    public List<TaskVo> getTaskDetail(Long projectId, String studentId) {
        List<Task> taskList = taskService.list(new LambdaQueryWrapper<Task>().eq(Task::getProjectId, projectId).eq(Task::getUserId, studentId));
        if (taskList != null) {
            return converterUtil.convertList(taskList, TaskVo.class);
        }
        return List.of();
    }

    /**
     * 学生查看自己参与的项目
     *
     * @param query 查询条件
     * @return 项目分页信息
     */
    @Override
    public IPage<ProjectPageVo> getMyProject(ProjectPageQuery query) {
        // 当前学生的id
        Long userId = SecurityUtils.getUserId();
        List<UserProject> userProjectList = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getUserId, userId));
        if (userProjectList.isEmpty()) {
            return new Page<>();
        }
        // 当前学生参与的项目id
        List<Long> projectIds2 = userProjectList.stream().map(UserProject::getProjectId).toList();


        Page<Project> projectPage = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getName() != null, Project::getName, query.getName());
        wrapper.eq(query.getStatus() != null, Project::getStatus, query.getStatus());
        wrapper.in(Project::getId, projectIds2);

        IPage<Project> page = this.page(projectPage, wrapper);

        // 如果没有数据直接返回
        if (page.getTotal() == 0) {
            return new Page<>();
        }

        List<Project> projectList = page.getRecords();

        // 获取项目id对应项目进度(节点)map
        List<Long> projectIds = projectList.stream().map(Project::getId).toList();
        List<ProjectNode> userProjects = projectNodeService.list(new LambdaQueryWrapper<ProjectNode>().in(ProjectNode::getProjectId, projectIds));
        Map<Long, List<ProjectNode>> map = userProjects.stream().collect(Collectors.groupingBy(ProjectNode::getProjectId));

        // 获取教师id对应教师姓名map
        List<Long> teacherIds = projectList.stream().map(Project::getTeacherId).toList();
        List<User> users = userService.listByIds(teacherIds);
        Map<Long, String> teacherMap = users.stream().collect(Collectors.toMap(User::getId, User::getName));

        // 对象转换
        List<ProjectPageVo> list = projectList.stream().map(project -> {
            ProjectPageVo projectPageVo = new ProjectPageVo();
            BeanUtil.copyProperties(project, projectPageVo);

            // 补全项目信息
            projectPageVo.setTeacherName(teacherMap.get(project.getTeacherId()));
            List<ProjectNode> projectNodes = map.get(project.getId());
            if (projectNodes == null || projectNodes.isEmpty()) {
                projectPageVo.setProcess(0F);
            } else {
                List<ProjectNode> nodeList = projectNodes.stream().filter(projectNode -> projectNode.getCurrentNode() == 1).toList();
                if (nodeList.isEmpty()) {
                    // 如果没有当前节点为1的节点,证明所有都已完成
                    projectPageVo.setProcess(100F);
                } else {
                    float sort = nodeList.get(0).getSort();
                    float percent = (sort - 1) / projectNodes.size();
                    projectPageVo.setProcess(percent * 100);
                }

            }

            return projectPageVo;
        }).toList();

        return new Page<ProjectPageVo>(query.getPageNum(), query.getPageSize(), page.getTotal()).setRecords(list);
    }

    /**
     * 获取我的项目下拉列表
     *
     * @return 下拉列表
     */
    @Override
    public List<Option<Long>> getMyProjectList() {
        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();

        // 此学生对应的项目
        List<UserProject> projectList = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getUserId, userId));

        if (projectList.isEmpty()) {
            return List.of();
        }

        return this.listByIds(projectList.stream()
                        .map(UserProject::getProjectId)
                        .toList())
                .stream()
                .map(item -> new Option<>(item.getId(), item.getName()))
                .toList();

    }

    /**
     * 队长获取我的担任队长的项目的下拉列表
     *
     * @param flag 判断历史项目还是当前进行中的项目
     * @return 下拉列表
     */
    @Override
    public List<ProjectVo> getMyCaptainProjectList(Integer flag) {
        // 获取我担任过队长的所有项目
        List<Project> myProjects = this.list(new LambdaQueryWrapper<Project>().eq(Project::getCaptainId, SecurityUtils.getUserId()));

        // 如果没有项目直接返回
        if (myProjects.isEmpty()) {
            return List.of();
        }

        // 如果flag是1,则获取当前进行中的项目
        if (flag == 1) {
            List<Project> projects = myProjects.stream().filter(item -> item.getStatus() == 1).toList();
            if (projects.isEmpty()) {
                return List.of();
            }
            return converterUtil.convertList(projects, ProjectVo.class);
        }

        return converterUtil.convertList(myProjects, ProjectVo.class);
    }

    /**
     * 获取项目节点下拉列表
     *
     * @return 下拉列表
     */
    @Override
    public List<ProjectNodeVo> getProjectNodeList(Long projectId) {
        List<ProjectNode> nodes = projectNodeService.list(new LambdaQueryWrapper<ProjectNode>().eq(ProjectNode::getProjectId, projectId));
        if (nodes.isEmpty()) {
            return List.of();
        }
        return converterUtil.convertList(nodes, ProjectNodeVo.class);
    }

    /**
     * 获取项目成员下拉列表
     *
     * @param projectId 项目id
     * @return 下拉列表
     */
    @Override
    public List<StudentVo> getProjectMemberList(Long projectId) {

        List<UserProject> userProjects = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getProjectId, projectId));

        if (!userProjects.isEmpty()) {
            List<Long> userIds = userProjects.stream().map(UserProject::getUserId).toList();
            List<User> users = userService.listByIds(userIds);
            return converterUtil.convertList(users, StudentVo.class);
        }

        return List.of();
    }

    /**
     * 退出项目
     *
     * @param projectId 项目id
     * @return 是否成功
     */
    @Override
    public boolean quitProject(Long projectId) {
        Long userId = SecurityUtils.getUserId();
        Project project = this.getById(projectId);

        if (project.getStatus() != 0) {
            throw new BusinessException("项目已开始,无法退出");
        }

        return userProjectService.remove(new LambdaQueryWrapper<UserProject>().eq(UserProject::getUserId, userId).eq(UserProject::getProjectId, projectId));

    }

    /**
     * 教师移除项目成员
     *
     * @param projectId 项目id
     * @param userId    用户id
     * @return 是否成功
     */
    @Override
    public boolean removeProject(Long projectId, Long userId) {
        Project project = this.getById(projectId);

        if (project.getStatus() != 0) {
            throw new BusinessException("项目已开始,无法移除");
        }

        return userProjectService.remove(new LambdaQueryWrapper<UserProject>().eq(UserProject::getUserId, userId).eq(UserProject::getProjectId, projectId));


    }
}

