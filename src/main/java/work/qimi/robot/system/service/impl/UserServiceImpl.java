package work.qimi.robot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.common.utils.EmailService;
import work.qimi.robot.common.utils.SendMessageUtils;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.mapper.UserMapper;
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.EmailForm;
import work.qimi.robot.system.model.form.UserForm;
import work.qimi.robot.system.model.form.UserRegisterForm;
import work.qimi.robot.system.model.query.TeacherPageQuery;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.*;
import work.qimi.robot.system.service.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;


/**
 * 用户信息表(User)表服务实现类
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:07
 */
@Slf4j
@Service("userService")
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private ConverterUtil converterUtil;

    @Autowired
    private UserRoleService userRoleService;

    @Autowired
    private RoleService roleService;

    @Autowired
    @Lazy  // 避免循环依赖
    private ProjectService projectService;

    @Autowired
    private UserProjectService userProjectService;

    @Autowired
    @Lazy  // 避免循环依赖
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @Autowired
    @Lazy  // 避免循环依赖
    private UserResourceService userResourceService;

    @Autowired
    private SendMessageUtils sendMessageUtils;



    /**
     * 根据用户名获取认证用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    @Override
    public UserAuthInfo getByUsername(String username) {
        return this.baseMapper.getUserAuthInfo(username);
    }

    /**
     * 获取登录用户信息
     *
     * @return {@link UserInfoVo}   用户信息
     */
    @Override
    public UserInfoVo getCurrentUserInfo() {

        String username = SecurityUtils.getUsername();

        // 获取登录用户基础信息
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .select(
                        User::getId,
                        User::getUsername,
                        User::getName,
                        User::getAvatar,
                        User::getTeacherId
                )
        );

        return converterUtil.toUserInfoVo(user);
    }

    /**
     * 获取用户分页列表
     *
     * @param query 分页信息
     * @return 用户信息
     */
    @Override
    public IPage<UserPageVo> getUserPageInfo(UserPageQuery query) {
        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();

        Page<User> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(query.getTeacherId() != null, User::getTeacherId, query.getTeacherId());
        wrapper.like(query.getUsername() != null, User::getUsername, query.getUsername());
        wrapper.like(query.getName() != null, User::getName, query.getName());
        wrapper.eq(query.getStatus() != null, User::getStatus, query.getStatus());
        if (query.getTimes() != null && !query.getTimes().isEmpty()) {
            wrapper.ge(query.getTimes().get(0) != null, User::getCreateTime, query.getTimes().get(0));
        }
        if (query.getTimes() != null && !query.getTimes().isEmpty()) {
            wrapper.le(query.getTimes().get(1) != null, User::getCreateTime, query.getTimes().get(1));
        }
        wrapper.orderByDesc(User::getId);

        // 如果要根据角色查询,则需特殊处理
        if (query.getRoleId() != null) {
            LambdaQueryWrapper<UserRole> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserRole::getRoleId, query.getRoleId());
            List<UserRole> userRoleList = userRoleService.list(queryWrapper);
            if (!userRoleList.isEmpty()) {
                // 如果用户角色列表不为空,则获取用户id
                List<Long> userIds = userRoleList.stream().map(UserRole::getUserId).toList();
                wrapper.in(User::getId, userIds);
            }
        }

        // 根据flag,不同角色不同数据
        if (query.getFlag() == 0) {
            wrapper.ne(User::getId, 0);
        } else if (query.getFlag() == 1) {
            wrapper.eq(User::getTeacherId, userId);
        } else if (query.getFlag() == 2) {
            User user = this.getById(userId);
            wrapper.eq(User::getTeacherId, user.getTeacherId());
        } else {
            throw new BusinessException("查询错误!当前用户的角色不存在");
        }

        Page<User> userPage = this.page(page, wrapper);

        // 如果为空则返回空
        if (userPage.getTotal() == 0) {
            return new Page<>();
        }

        List<User> users = userPage.getRecords();

        // 用户id
        List<Long> userIds = users.stream().map(User::getId).toList();

        // 角色id
        List<UserRole> userRoleList = userRoleService.list(new LambdaQueryWrapper<UserRole>().in(UserRole::getUserId, userIds));

        // 用户id对应角色id列表
        Map<Long, List<Long>> userRoleMap = userRoleList.stream()
                .collect(Collectors.groupingBy(
                        // 按 userId 分组
                        UserRole::getUserId,
                        // 每组收集 roleId
                        Collectors.mapping(UserRole::getRoleId, Collectors.toList())
                ));

        Set<Long> roleIds = userRoleList.stream().map(UserRole::getRoleId).collect(Collectors.toSet());
        List<Role> roles = roleService.listByIds(roleIds);
        // 角色id对应角色
        Map<Long, String> map = roles.stream().collect(Collectors.toMap(Role::getId, Role::getName));


        // 对象转换
        List<UserPageVo> pageVoList = users.stream().map(user -> {
            UserPageVo userPageVo = new UserPageVo();
            BeanUtil.copyProperties(user, userPageVo);
            // 此用户对应的角色列表
            List<Long> roleList = userRoleMap.get(user.getId());

            String roleNames = roleList.stream()
                    .map(map::get) // map 是 roleId -> roleName 的映射
                    .collect(Collectors.joining(","));

            userPageVo.setRole(roleNames);
            return userPageVo;
        }).toList();

        return new Page<UserPageVo>(userPage.getCurrent(), userPage.getSize(), userPage.getTotal()).setRecords(pageVoList);
    }

    /**
     * 个人信息
     *
     * @param userId 用户id
     * @return 个人信息
     */
    @Override
    public UserProfileVo getUserProfile(Long userId) {
        User user = this.getById(userId);
        return converterUtil.convert(user, UserProfileVo.class);
    }

    /**
     * 获取用户表单数据
     *
     * @param userId 用户ID
     * @return {@link UserForm} 用户表单数据
     */
    @Override
    public UserForm getUserFormData(Long userId) {
        // 要查询的用户对象
        User user = this.getById(userId);
        UserForm userForm = converterUtil.convert(user, UserForm.class);

        // 获取当前用户的角色id集合
        LambdaQueryWrapper<UserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserRole::getUserId, userId);
        List<Long> roleIds = userRoleService.list(wrapper).stream().map(UserRole::getRoleId).toList();
        userForm.setRoleIds(roleIds);

        // 当前登录用户对应的教师
        Long teacherId = user.getTeacherId();
        if (teacherId != null) {
            User teacher = this.getById(teacherId);
            userForm.setTeacherName(teacher.getUsername());
        }

        // 获取当前登录用户参与的项目信息
        LambdaQueryWrapper<UserProject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserProject::getUserId, userId);
        List<Long> projectIds = userProjectService.list(queryWrapper).stream().map(UserProject::getProjectId).toList();

        // 如果项目id为空,则说明没有参与项目
        if (projectIds.isEmpty()) {
            return userForm;
        }
        List<Project> projects = projectService.listByIds(projectIds);
        Set<Long> teacherIds = projects.stream().map(Project::getTeacherId).collect(Collectors.toSet());
        List<User> teacherList = this.listByIds(teacherIds);
        Map<Long, String> map = teacherList.stream().collect(Collectors.toMap(User::getId, User::getName));

        List<ProjectVo> projectVos = projects.stream().map(item -> {
            ProjectVo projectVo = new ProjectVo();
            BeanUtil.copyProperties(item, projectVo);
            projectVo.setTeacherName(map.get(item.getTeacherId()));
            return projectVo;
        }).toList();

        userForm.setProjectList(projectVos);

        return userForm;
    }

    /**
     * 新增用户
     *
     * @param userRegisterForm 用户表单对象
     * @return true|false
     */
    @Override
    public boolean saveUser(UserRegisterForm userRegisterForm) {

        String username = userRegisterForm.getUsername();

        Assert.isTrue(username.length() == 5 || username.length() == 10, "教务网中无此用户!请输入正确学号/工号!");

        long count = this.count(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        Assert.isTrue(count == 0, "用户名已存在");

        // 实体转换 form->entity
        User entity = converterUtil.convert(userRegisterForm, User.class);

        // 设置默认加密密码
        String defaultEncryptPwd = passwordEncoder.encode(userRegisterForm.getPassword());
        entity.setPassword(defaultEncryptPwd);

        // 设置默认头像
        List<String> avatarList = new ArrayList<>();
        avatarList.add("https://p329.oss-cn-beijing.aliyuncs.com/avatar/avatar1.jpg");
        avatarList.add("https://p329.oss-cn-beijing.aliyuncs.com/avatar/avatar2.jpg");
        avatarList.add("https://p329.oss-cn-beijing.aliyuncs.com/avatar/avatar3.jpg");
        avatarList.add("https://p329.oss-cn-beijing.aliyuncs.com/avatar/avatar4.jpg");
        avatarList.add("https://p329.oss-cn-beijing.aliyuncs.com/avatar/avatar5.jpg");

        entity.setAvatar(avatarList.get(new Random().nextInt(avatarList.size())));

        // 新增用户
        boolean result = this.save(entity);

        if (result) {
            // 保存用户角色
            userRoleService.saveUserRoles(entity.getId(), username.length() == 5 ? new ArrayList<>(List.of(2L)) : new ArrayList<>(List.of(4L)));
        }
        return result;
    }


    /**
     * 更新用户
     *
     * @param userId   用户ID
     * @param userForm 用户表单对象
     * @return true|false
     */
    @Override
    @Transactional
    public boolean updateUser(Long userId, UserForm userForm) {

        String username = userForm.getUsername();

        long count = this.count(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .ne(User::getId, userId)
        );
        Assert.isTrue(count == 0, "用户名已存在");

        // form -> entity
        User entity = converterUtil.convert(userForm, User.class);

        // 修改用户
        boolean result = this.updateById(entity);
// 修改用户,角色集合可以为空
//        if (result) {
//            // 保存用户角色
//            userRoleService.saveUserRoles(entity.getId(), userForm.getRoleIds());
//        }
        return result;
    }

    /**
     * 删除用户
     *
     * @param idsStr 用户ID，多个以英文逗号(,)分割
     * @return true|false
     */
    @Override
    public boolean deleteUsers(String idsStr) {
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的用户数据为空");
        // 逻辑删除
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return this.removeByIds(ids);

    }

    @Override
    public List<Option<Long>> listTeacherOptions() {

        // 教师角色id是2
        List<Long> teacherIds = userRoleService
                .list(new LambdaQueryWrapper<UserRole>()
                        .eq(UserRole::getRoleId, 2L))
                .stream()
                .map(UserRole::getUserId)
                .toList();

        return this.listByIds(teacherIds).stream().map(item -> new Option<>(item.getId(), item.getName())).toList();

    }

    /**
     * 重置密码
     *
     * @param userId   用户ID
     * @param password 密码重置表单数据
     * @return true|false
     */
    @Override
    public boolean resetPassword(Long userId, String password) {
        return this.update(new LambdaUpdateWrapper<User>()
                .eq(User::getId, userId)
                .set(User::getPassword, passwordEncoder.encode(password))
        );
    }

    /**
     * @param projectId
     * @return
     */
    @Override
    public List<Option<Long>> listProjectStudentsOptions(String projectId) {
        List<UserProject> userProjects = userProjectService.list(new LambdaQueryWrapper<UserProject>().eq(UserProject::getProjectId, projectId));
        if (userProjects.isEmpty()) {
            return List.of();
        }
        List<Long> userIds = userProjects.stream().map(UserProject::getUserId).toList();

        // 这里可能包含老师,去除老师
        Project project = projectService.getById(projectId);
        List<Long> studentIds = userIds.stream().filter(item -> !item.equals(project.getTeacherId())).toList();
        if (studentIds.isEmpty()) {
            return List.of();
        }

        return this.listByIds(studentIds).stream().map(item -> new Option<>(item.getId(), item.getName())).toList();

    }

    @Override
    public Integer getUserNum() {
        long count = this.count();
        return Math.toIntExact(count - 1);
    }

    @Override
    public Integer getTeacherStudent() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getTeacherId, SecurityUtils.getUserId());
        return Math.toIntExact(this.count(wrapper));
    }

    @Override
    public List<Map<String, Object>> getEcharts(int days) {
        LocalDate today = LocalDate.now();
        LocalDate startDate = today.minusDays(days - 1);
        LocalDateTime startDateTime = startDate.atStartOfDay();

        // 一次性查出需要时间段内所有的 Project
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(User::getInsertTime, startDateTime);
        wrapper.eq(User::getTeacherId, SecurityUtils.getUserId());
        List<User> users = this.list(wrapper);

        // 初始化每天的计数器
        Map<String, Integer> dateCountMap = new LinkedHashMap<>();
        for (int i = 0; i < days; i++) {
            LocalDate date = startDate.plusDays(i);
            dateCountMap.put(date.toString(), 0);
        }

        // 遍历所有项目，根据日期归类
        for (User user : users) {
            LocalDate createDate = user.getInsertTime().toLocalDate();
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

    @Override
    public IPage<TeacherPageVo> getAllTeacherAndMember(TeacherPageQuery query) {

        // 获取所有角色为教师的数据
        List<UserRole> userRoleList = userRoleService.list(new LambdaQueryWrapper<UserRole>().eq(UserRole::getRoleId, 2));
        if (userRoleList.isEmpty()) {
            return new Page<>();
        }

        List<Long> teacherIds = userRoleList.stream().map(UserRole::getUserId).toList();

        Page<User> userPage = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(query.getName() != null, User::getName, query.getName());
        wrapper.in(User::getId, teacherIds);

        Page<User> page = this.page(userPage, wrapper);

        if (page.getTotal() == 0) {
            return new Page<>();
        }

        // 教师列表
        List<User> teacherList = page.getRecords();
        List<Long> teacherIds2 = teacherList.stream().map(User::getTeacherId).toList();
        // 教师对应的学生列表
        List<User> studentList = this.list(new LambdaQueryWrapper<User>().eq(User::getTeacherId, teacherIds2));
        // 教师id对应学生列表map
        Map<Long, List<User>> map = studentList.stream().collect(Collectors.groupingBy(User::getTeacherId));

        List<TeacherPageVo> voList = teacherList.stream().map(teacher -> {
            TeacherPageVo vo = new TeacherPageVo();
            BeanUtil.copyProperties(teacher, vo);

            List<User> students = map.get(teacher.getId());

            // student转成vo设置到TeacherPageVo中
            List<StudentVo> studentVos = converterUtil.convertList(students, StudentVo.class);
            vo.setMembers(studentVos);
            return vo;
        }).toList();


        return new Page<TeacherPageVo>(page.getCurrent(), page.getSize(), page.getTotal()).setRecords(voList);
    }

    @Override
    @Transactional
    public boolean sendEmail(EmailForm emailForm) {
        // 重置密码发送邮件 todo

        if (StrUtil.isBlank(emailForm.getUsername())) {
            throw new BusinessException("账号不能为空");
        }

        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, emailForm.getUsername()));

        if (user == null) {
            throw new BusinessException("账号不存在");
        }

        String email = user.getEmail();
        if (email == null) {
            throw new BusinessException("该账号未绑定邮箱");
        }

        // 生成验证码
        String code = RandomUtil.randomNumbers(6);

        // 发邮件
        emailService.sendEmail(email, "重置密码", "您的验证码为:" + code + "\n 有效期为5分钟");

        // 将验证码保存到redis中
        redisTemplate.opsForValue().set(emailForm.getUsername(), code, 300, TimeUnit.SECONDS);

        return true;
    }

    @Override
    public boolean forgetPassword(EmailForm emailForm) {
        // 重置密码
        // 从redis中获取验证码
        String code = redisTemplate.opsForValue().get(emailForm.getUsername());

        if (StrUtil.isBlank(code) || !code.equals(emailForm.getCode())) {
            throw new BusinessException("验证码错误");
        }

        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, emailForm.getUsername()));
        if (user == null) {
            throw new BusinessException("账号不存在");
        }

        user.setPassword(passwordEncoder.encode(emailForm.getPassword()));
        return this.updateById(user);

    }

    @Override
    @Transactional
    public boolean removeMember(Long studentId) {
        // todo 移除成员
        // 判断资源是否有未归还的
        LambdaQueryWrapper<UserResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserResource::getUserId, studentId)
                .eq(UserResource::getIsReturn, 0);
        if (!userResourceService.list(wrapper).isEmpty()) {
            throw new BusinessException("此成员还有未归还的资源，无法移除");
        }

        // 判断是否有未完成的项目
        LambdaQueryWrapper<UserProject> wrapper2 = new LambdaQueryWrapper<>();
        wrapper2.eq(UserProject::getUserId, studentId);
        List<UserProject> userProjects = userProjectService.list(wrapper2);
        if (!userProjects.isEmpty()) {
            List<Long> projectIds = userProjects.stream().map(UserProject::getProjectId).toList();
            List<Project> projects = projectService.listByIds(projectIds);
            for (Project project : projects) {
                if (project.getStatus() != 2) {
                    throw new BusinessException("此成员还有未完成的项目，无法移除");
                }
            }
        }

        User student = this.getById(studentId);
        student.setTeacherId(null);

        // 移除之前发个消息
        User teacher = this.getById(SecurityUtils.getUserId());
        sendMessageUtils.sendNotice(studentId,"移除通知","教师"+teacher.getName()+"已将您移除ta的团队");

        return this.updateById(student);
    }

    /**
     * 主动退出教师
     * @return 是否成功
     */
    @Override
    @Transactional
    public boolean quitTeacher() {
        Long userId = SecurityUtils.getUserId();
        // 判断资源是否有未归还的
        LambdaQueryWrapper<UserResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserResource::getUserId, userId)
                .eq(UserResource::getIsReturn, 0);
        if (!userResourceService.list(wrapper).isEmpty()) {
            throw new BusinessException("您还有未归还的资源，请先归还");
        }

        // 判断是否有未完成的项目
        LambdaQueryWrapper<UserProject> wrapper2 = new LambdaQueryWrapper<>();
        wrapper2.eq(UserProject::getUserId, userId);
        List<UserProject> userProjects = userProjectService.list(wrapper2);
        if (!userProjects.isEmpty()) {
            List<Long> projectIds = userProjects.stream().map(UserProject::getProjectId).toList();
            List<Project> projects = projectService.listByIds(projectIds);
            for (Project project : projects) {
                if (project.getStatus() != 2) {
                    throw new BusinessException("您还有未完成的项目，请先完成");
                }
            }
        }

        User user = this.getById(userId);

        // 推出之前发个消息
        User teacher = this.getById(SecurityUtils.getUserId());
        sendMessageUtils.sendNotice(user.getTeacherId(),"退出通知","学生"+user.getName()+"已退出您的团队");


        // 退出教师

        user.setTeacherId(null);
        return this.updateById(user);
    }


}
