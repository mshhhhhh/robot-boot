package work.qimi.robot.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.common.utils.SendMessageUtils;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.ApproveMapper;
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.ApproveForm;
import work.qimi.robot.system.model.query.ApprovePageQuery;
import work.qimi.robot.system.model.vo.ApprovePageVo;
import work.qimi.robot.system.service.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * (Approve)表服务实现类
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:48
 */
@Service("approveService")
public class ApproveServiceImpl extends ServiceImpl<ApproveMapper, Approve> implements ApproveService {

    @Autowired
    private ConverterUtil converterUtil;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRoleService userRoleService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private ResourceService resourceService;
    @Autowired
    private ProjectService projectService;
    @Autowired
    private UserResourceService userResourceService;
    @Autowired
    private UserProjectService userProjectService;
    @Autowired
    private SendMessageUtils sendMessageUtils;

    /**
     * 分页查询
     *
     * @param query 查询参数
     * @return 分页数据
     */
    @Override
    public Page<ApprovePageVo> getApprovePage(ApprovePageQuery query) {
        Page<Approve> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Approve> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getTitle() != null, Approve::getTitle, query.getTitle());
        if (query.getTimes() != null && query.getTimes().size() == 2) {
            wrapper.between(Approve::getCreateTime, query.getTimes().get(0), query.getTimes().get(1));
        }
        wrapper.eq(query.getStatus() != null, Approve::getStatus, query.getStatus());
        wrapper.orderByDesc(Approve::getCreateTime);

        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();


        wrapper.eq(Approve::getApproverId, userId);
        wrapper.eq(Approve::getType, query.getFlag());

        Page<Approve> approvePage = this.page(page, wrapper);

        List<Approve> records = approvePage.getRecords();

        // 如果查到的是空的直接返回
        if (records.isEmpty()) {
            return new Page<>();
        }

        // 用户id和名字对应
        List<Long> userIds = records.stream().map(Approve::getUserId).toList();
        List<User> users = userService.listByIds(userIds);
        Map<Long, User> userMap = users.stream().collect(Collectors.toMap(User::getId, item -> item));

        // 负责教师id对应name
        List<Long> teacherIds = users.stream().map(User::getTeacherId).toList();
        List<User> teachers = userService.listByIds(teacherIds);
        Map<Long, String> teacherMap = teachers.stream().collect(Collectors.toMap(User::getId, User::getName));


        // 设备id和名称对应
        Map<Long, String> projectMap = new HashMap<>();
        List<Long> projectIds = records.stream().map(Approve::getProjectId).toList();
        if (!projectIds.isEmpty()) {
            projectMap = projectService.listByIds(projectIds).stream().collect(Collectors.toMap(Project::getId, Project::getName));
        }

        // 设备id和名称对应
        Map<Long, String> resourceMap = new HashMap<>();
        List<Long> resourceIds = records.stream().map(Approve::getResourceId).toList();
        if (!resourceIds.isEmpty()) {
            resourceMap = resourceService.listByIds(resourceIds).stream().collect(Collectors.toMap(Resource::getId, Resource::getName));
        }

        // 处理后的集合
        Map<Long, String> finalResourceMap = resourceMap;
        Map<Long, String> finalProjectMap = projectMap;
        List<ApprovePageVo> list = records.stream().map(item -> {
            ApprovePageVo vo = new ApprovePageVo();
            BeanUtil.copyProperties(item, vo);
            vo.setResourceName(finalResourceMap.get(item.getResourceId()));
            vo.setProjectName(finalProjectMap.get(item.getProjectId()));
            vo.setName(userMap.get(item.getUserId()).getName());
            vo.setAvatar(userMap.get(item.getUserId()).getAvatar());
            vo.setMobile(userMap.get(item.getUserId()).getMobile());
            vo.setUsername(userMap.get(item.getUserId()).getUsername());
            vo.setTeacherName(teacherMap.get(userMap.get(item.getUserId()).getTeacherId()));
            return vo;
        }).toList();


        return new Page<ApprovePageVo>(approvePage.getCurrent(), approvePage.getSize(), approvePage.getTotal()).setRecords(list);
    }

    /**
     * 通过审批,做一些事儿
     *
     * @param approveId id
     * @return 是否成功
     */
    @Override
    @Transactional
    public boolean accessApprove(Long approveId) {
        // 获取此对象
        Approve approve = this.getById(approveId);

        // 更新状态
        approve.setStatus(1);
        this.updateById(approve);

        // 判断是什么类型的审批
        // 0管理员看到设备审批记录
        // 1教师的人员流动审批/
        // 2教师的设备借用审批/
        // 3教师的项目成员审批/
        // 4学生的被老师邀请进项目的审批


        boolean result = false;

        switch (approve.getType()) {
            case 0 -> {
                // 0 管理员看到设备审批记录，创建借用记录

                // 先判断是否足够
                Resource resource = resourceService.getById(approve.getResourceId());
                if (resource.getRemainNum() < approve.getNum()) {
                    throw new BusinessException("资源数量不足");
                }


                UserResource userResource = new UserResource();
                userResource.setResourceId(approve.getResourceId());
                userResource.setUserId(approve.getUserId());
                userResource.setBorrowReason(approve.getApplyReason());
                userResource.setDays(approve.getDays());
                userResource.setBorrowNum(approve.getNum());


                // 申请人id
                Long userId = approve.getUserId();
                User user = userService.getById(userId);
                userResource.setTeacherId(user.getTeacherId());

                // 判断是否是消耗品,来设置归还状态
                userResource.setIsReturn(resource.getIsSupplies() ? 2 : 0);

                result = userResourceService.save(userResource);

                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批通知", "您借用" + resource.getName() + "的审批已通过!请尽快领取");

            }
            case 1 -> {
                // 1 教师的人员流动审批，将其加入教师团队
                Long teacherId = approve.getApproverId();
                User teacher = userService.getById(teacherId);
                Long userId = approve.getUserId();
                User user = userService.getById(userId);
                user.setTeacherId(teacherId);
                user.setInsertTime(LocalDateTime.now());
                result = userService.updateById(user);
                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批通知", "您申请加入" + teacher.getName() + "老师团队的审批已通过!");

            }
            case 2 -> {
                // 2 教师的设备借用审批，将其转发给管理员
                Approve approveToAdmin = new Approve();
                BeanUtil.copyProperties(approve, approveToAdmin);
                approveToAdmin.setId(null);
                approveToAdmin.setApproverId(7L);
                approveToAdmin.setStatus(0);
                approveToAdmin.setType(0);
                result = this.save(approveToAdmin);

            }
            case 3 -> {
                // 3 教师的项目成员审批，将学生加入项目组
                Project project = projectService.getById(approve.getProjectId());
                // 项目总人数
                Integer num = project.getNum();

                // 查询目前多少人了
                List<UserProject> userProjectList = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getProjectId, approve.getProjectId()));

                if (!userProjectList.isEmpty() && userProjectList.size() >= num){
                    throw new BusinessException("项目人数已满");
                }

                UserProject userProject = new UserProject();
                userProject.setProjectId(approve.getProjectId());
                userProject.setUserId(approve.getUserId());
                result = userProjectService.save(userProject);
                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批通知", "您申请加入" + project.getName() + "项目的审批已通过!");

            }
            case 4 -> {
                // 4 学生的被老师邀请进项目的审批，加入项目组
                Project project = projectService.getById(approve.getProjectId());
                // 项目总人数
                Integer num = project.getNum();

                // 查询目前多少人了
                List<UserProject> userProjectList = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getProjectId, approve.getProjectId()));

                if (!userProjectList.isEmpty() && userProjectList.size() >= num){
                    throw new BusinessException("项目人数已满");
                }
                UserProject userProject = new UserProject();
                userProject.setProjectId(approve.getProjectId());
                userProject.setUserId(approve.getApproverId());
                User student = userService.getById(approve.getApproverId());
                result = userProjectService.save(userProject);
                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批通知", student.getName() + "已同意加入" + project.getName() + "项目!");

            }
        }


        return result;
    }

    /**
     * 拒绝审批,改变审批单状态
     *
     * @param approveId id
     * @return 是否成功
     */
    @Override
    public boolean refuseApprove(Long approveId, String rejectReason) {

        Approve approve = this.getById(approveId);
        approve.setStatus(2);
        approve.setRejectReason(rejectReason);

        switch (approve.getType()) {
            case 0 -> {
                Resource resource = resourceService.getById(approve.getResourceId());
                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批拒绝通知",
                        "管理员拒绝了您借用" + resource.getName() + "的审批,理由是"
                                + rejectReason);

            }
            case 1 -> {
                User teacher = userService.getById(approve.getApproverId());

                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批拒绝通知",
                        teacher.getName()+"老师拒绝了您加入ta团队的审批"+",理由是"
                                + rejectReason);
            }
            case 2 -> {
                User teacher = userService.getById(approve.getApproverId());
                Resource resource = resourceService.getById(approve.getResourceId());

                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批拒绝通知",
                        teacher.getName()+"老师拒绝了您借用"+resource.getName()+"的审批"+",理由是"
                                + rejectReason);
            }
            case 3 -> {
                User teacher = userService.getById(approve.getApproverId());
                Project project = projectService.getById(approve.getProjectId());

                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批拒绝通知",
                        teacher.getName()+"老师拒绝了您加入"+project.getName()+"项目的审批"+",理由是"
                                + rejectReason);
            }
            case 4 -> {

                User student = userService.getById(approve.getApproverId());
                Project project = projectService.getById(approve.getProjectId());
                // 通过审批发通知
                sendMessageUtils.sendNotice(approve.getUserId(), "审批拒绝通知",
                        student.getName()+"拒绝了您邀请ta加入"+project.getName()+"项目"+",理由是"
                                + rejectReason);
            }
        }



        return this.updateById(approve);
    }

    /**
     * 发起审批
     *
     * @param approveForm 审批表单
     * @return 是否成功
     */
    @Override
    public boolean sendApprove(ApproveForm approveForm) {
        // 根据发起的类型判断审批人等信息
        Integer type = approveForm.getType();
        Approve approve = converterUtil.convert(approveForm, Approve.class);
        approve.setStatus(0);
        Long userId = SecurityUtils.getUserId();
        approve.setUserId(userId);
        User user = userService.getById(userId);

        /**
         * type必传
         * type=1 学生发起申请加入教师团队的审批,需要传教师id
         * type=2 学生发给教师设备借用审批,需要传设备id
         * type=3 学生发教师的加入项目审批,需要传项目id
         * type=4 老师发起的,邀请学生进项目的审批,需要传项目id和学生id
         */
        switch (type) {
//            case 0 -> {
//                // 发给管理员的设备审批
//                approve.setApproverId(7L);
//                Resource resource = resourceService.getById(approveForm.getResourceId());
//                approve.setTitle(user.getName() + "借用" + resource.getName() + "的审批");
//            }
            case 1 -> {
                // 申请加入教师团队的审批
                approve.setTitle(user.getName() + "申请加入您的团队");
                approve.setApproverId(approveForm.getTeacherId());
                User teacher = userService.getById(approveForm.getTeacherId());

                // 发起审批发通知
                sendMessageUtils.sendNotice(userId, "审批通知", "您已申请加入" + teacher.getName() + "老师的团队,请等待老师审批!");

            }
            case 2 -> {
                // 发给教师设备借用审批
                approve.setApproverId(user.getTeacherId());
                Resource resource = resourceService.getById(approveForm.getResourceId());
                approve.setTitle(user.getName() + "申请借用" + resource.getName());
                // 发起审批发通知
                sendMessageUtils.sendNotice(userId, "审批通知", "您已申请借用" + resource.getName() + ",请等待审批!");

            }
            case 3 -> {
                // 教师的项目成员审批
                approve.setApproverId(user.getTeacherId());
                approve.setProjectId(approveForm.getProjectId());
                Project project = projectService.getById(approveForm.getProjectId());
                approve.setTitle(user.getName() + "申请加入" + project.getName() + "项目");
                // 发起审批发通知
                sendMessageUtils.sendNotice(userId, "审批通知", "您已申请加入" + project.getName() + "项目,请等待审批!");

            }
            case 4 -> {
                // 学生的被老师邀请进项目的审批
                approve.setProjectId(approveForm.getProjectId());
                approve.setApproverId(approveForm.getStudentId());
                User student = userService.getById(approveForm.getStudentId());
                Long teacherId = SecurityUtils.getUserId();
                User teacher = userService.getById(teacherId);
                Project project = projectService.getById(approveForm.getProjectId());
                approve.setTitle(teacher.getName() + "邀请您加入" + project.getName() + "项目");
                // 发起审批发通知
                sendMessageUtils.sendNotice(userId, "审批通知", "您已邀请"+student.getName()+"加入" + project.getName() + "项目,请等待ta的答复!");
                sendMessageUtils.sendNotice(student.getId(), "审批通知", user.getName()+"老师已邀请您加入" + project.getName() + "项目,尽快答复!");

            }

            default -> {
                throw new BusinessException("类型错误");
            }
        }

        return this.save(approve);
    }

}
