package work.qimi.youlai.core.security.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import work.qimi.youlai.core.security.model.SysUserDetails;
import work.qimi.youlai.shared.auth.model.UserAuthInfo;
import work.qimi.youlai.system.service.UserService;

/**
 * @author 木生火
 */
@Service
@Slf4j
public class SysUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        log.error("执行认证");
        UserAuthInfo userAuthInfo = userService.getByUsername(username);
        if (userAuthInfo != null) {
            return new SysUserDetails(userAuthInfo);
        }

        throw new UsernameNotFoundException(username);

    }
}
