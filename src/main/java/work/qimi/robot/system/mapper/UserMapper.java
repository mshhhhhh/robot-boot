package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.model.entity.User;

/**
 * 用户持久层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名获取认证信息
     *
     * @param username 用户名
     * @return 当前认证用户信息
     */
    UserAuthInfo getUserAuthInfo(String username);


}
