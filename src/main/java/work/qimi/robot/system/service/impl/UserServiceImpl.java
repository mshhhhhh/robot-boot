package work.qimi.robot.system.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.qimi.robot.common.constants.SystemConstants;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.mapper.UserMapper;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.UserForm;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserInfoVO;
import work.qimi.robot.system.model.vo.UserPageVO;
import work.qimi.robot.system.model.vo.UserProfileVO;
import work.qimi.robot.system.service.UserRoleService;
import work.qimi.robot.system.service.UserService;

import java.util.Arrays;
import java.util.List;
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
    @Lazy  // 避免循环依赖
    private PasswordEncoder passwordEncoder;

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
     * @return {@link UserInfoVO}   用户信息
     */
    @Override
    public UserInfoVO getCurrentUserInfo() {

        String username = SecurityUtils.getUsername();

        // 获取登录用户基础信息
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .select(
                        User::getId,
                        User::getUsername,
                        User::getName,
                        User::getAvatar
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
    public IPage<UserPageVO> getUserPageInfo(UserPageQuery query) {
//        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
//        wrapper
//                .eq(query.getUsername() != null, User::getUsername, query.getUsername())
//                .eq(query.getName() != null, User::getName, query.getName());
//
//        Page<User> page = this.page(new Page<>(query.getPageNum(), query.getPageSize()), wrapper);

        return this.baseMapper.getUserPageInfo(new Page<>(query.getPageNum(),query.getPageSize()),query);
    }

    /**
     * 个人信息
     * @param userId 用户id
     * @return 个人信息
     */
    @Override
    public UserProfileVO getUserProfile(Long userId) {
        User user = this.getById(userId);
        return converterUtil.convert(user, UserProfileVO.class);
    }

    /**
     * 获取用户表单数据
     *
     * @param userId 用户ID
     * @return {@link UserForm} 用户表单数据
     */
    @Override
    public UserForm getUserFormData(Long userId) {
        return this.baseMapper.getUserFormData(userId);
    }

    /**
     * 新增用户
     *
     * @param userForm 用户表单对象
     * @return true|false
     */
    @Override
    public boolean saveUser(UserForm userForm) {

        String username = userForm.getUsername();

        long count = this.count(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        Assert.isTrue(count == 0, "用户名已存在");

        // 实体转换 form->entity
        User entity = converterUtil.convert(userForm, User.class);

        // 设置默认加密密码
        String defaultEncryptPwd = passwordEncoder.encode(SystemConstants.DEFAULT_PASSWORD);
        entity.setPassword(defaultEncryptPwd);

        // 新增用户
        boolean result = this.save(entity);

        if (result) {
            // 保存用户角色
            userRoleService.saveUserRoles(entity.getId(), userForm.getRoleIds());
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

        if (result) {
            // 保存用户角色
            userRoleService.saveUserRoles(entity.getId(), userForm.getRoleIds());
        }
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


}
