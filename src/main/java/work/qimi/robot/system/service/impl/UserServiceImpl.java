package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.mapper.UserMapper;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.vo.UserInfoVO;
import work.qimi.robot.system.service.UserService;
import org.springframework.stereotype.Service;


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
                        User::getNickname,
                        User::getAvatar
                )
        );

        return converterUtil.toUserInfoVo(user);
    }

}
