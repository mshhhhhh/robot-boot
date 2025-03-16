package work.qimi.youlai.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import work.qimi.youlai.shared.auth.model.UserAuthInfo;
import work.qimi.youlai.system.model.entity.User;
import work.qimi.youlai.system.model.vo.UserInfoVO;

/**
 * 用户信息表(User)表服务接口
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:07
 */
public interface UserService extends IService<User> {


    UserAuthInfo getByUsername(String username);

    UserInfoVO getCurrentUserInfo();
}
