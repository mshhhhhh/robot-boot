package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserInfoVO;
import work.qimi.robot.system.model.vo.UserPageVO;

/**
 * 用户信息表(User)表服务接口
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:07
 */
public interface UserService extends IService<User> {


    UserAuthInfo getByUsername(String username);

    UserInfoVO getCurrentUserInfo();

    IPage<UserPageVO> getUserPageInfo(UserPageQuery query);

}
