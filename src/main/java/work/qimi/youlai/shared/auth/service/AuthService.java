package work.qimi.youlai.shared.auth.service;


import work.qimi.youlai.shared.auth.model.AuthTokenResponse;
import work.qimi.youlai.shared.auth.model.CaptchaResponse;
import work.qimi.youlai.shared.auth.model.RefreshTokenRequest;

/**
 * 认证服务接口
 *
 * @author 木生火
 * @since 2025年1月6日
 */
public interface AuthService {

    /**
     * 登录
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录结果
     */
    AuthTokenResponse login(String username, String password);

    /**
     * 获取验证码
     *
     * @return 验证码
     */
    CaptchaResponse getCaptcha();

    /**
     * 刷新令牌
     *
     * @param request 刷新令牌请求参数
     * @return 登录结果
     */
    AuthTokenResponse refreshToken(RefreshTokenRequest request);

    void logout();
}
