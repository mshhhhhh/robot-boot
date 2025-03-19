package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.mapper.UserMapper;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserInfoVO;
import work.qimi.robot.system.model.vo.UserPageVO;
import work.qimi.robot.system.model.vo.UserProfileVO;
import work.qimi.robot.system.service.UserService;


/**
 * 用户信息表(User)表服务实现类
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:07
 */
@Slf4j
@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private ConverterUtil converterUtil;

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
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper
                .eq(query.getUsername() != null, User::getUsername, query.getUsername())
                .eq(query.getName() != null, User::getName, query.getName());

        Page<User> page = this.page(new Page<>(query.getPageNum(), query.getPageSize()), wrapper);
        return converterUtil.convertPage(page, UserPageVO.class);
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

}
