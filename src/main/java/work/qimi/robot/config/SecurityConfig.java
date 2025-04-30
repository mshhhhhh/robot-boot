package work.qimi.robot.config;

import cn.hutool.captcha.generator.CodeGenerator;
import cn.hutool.core.util.ArrayUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import work.qimi.robot.config.property.SecurityProperties;
import work.qimi.robot.core.security.exception.MyAccessDeniedHandler;
import work.qimi.robot.core.security.exception.MyAuthenticationEntryPoint;
import work.qimi.robot.core.security.filter.CaptchaValidationFilter;
import work.qimi.robot.core.security.filter.JwtAuthenticationFilter;
import work.qimi.robot.core.security.service.SysUserDetailsService;
import work.qimi.robot.core.security.util.JwtTokenUtil;

/**
 * @author 木生火
 * <p>
 * 登录流程
 * 1. 用户提交登录请求
 * 用户通过客户端（如浏览器或 Postman）发送登录请求（通常是 POST 请求）到登录接口 /login，提供用户名和密码。
 * <p>
 * 2. UsernamePasswordAuthenticationFilter 处理登录请求
 * Spring Security 的过滤器链会拦截 /login 请求，UsernamePasswordAuthenticationFilter 处理此请求：
 * <p>
 * 提取认证信息：从请求中提取用户名和密码，封装为未认证的 UsernamePasswordAuthenticationToken 对象。
 * <p>
 * 交给 AuthenticationManager： AuthenticationManager 将认证请求分派给 AuthenticationProvider（如 DaoAuthenticationProvider），并执行以下操作：
 * <p>
 * 调用 UserDetailsService 加载用户信息。
 * 使用 PasswordEncoder 校验用户提交的密码是否正确。
 * 认证结果：
 * <p>
 * 如果认证成功，生成已认证的 Authentication 对象，存储到 SecurityContextHolder。
 * 同时，由你的代码逻辑生成一个 JWT，返回给客户端。
 * 3. 生成 JWT
 * 如果认证成功，你的代码会生成一个 JWT Token（可能在自定义 AuthenticationSuccessHandler 中完成），并将其返回到客户端。
 */
@Slf4j
@Configuration // spring配置类
@EnableWebSecurity // 启用 Web 安全性配置
@EnableMethodSecurity // 启用方法级别的安全性
@RequiredArgsConstructor // 提供的是 包含所有 final 字段和被 @NonNull 标注字段的构造方法
public class SecurityConfig {
    // 使用构造器注入

    private final RedisTemplate<String, String> redisTemplate;

    private final CodeGenerator codeGenerator;

    private final SecurityProperties securityProperties;

    private final SysUserDetailsService sysUserDetailsService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().permitAll() // 放行所有请求
//                )
                .authorizeHttpRequests(requestMatcherRegistry -> {
                            // 忽略认证的 URI 地址
                            String[] ignoreUrls = securityProperties.getIgnoreUrls();
                            if (ArrayUtil.isNotEmpty(ignoreUrls)) {
                                requestMatcherRegistry.requestMatchers(ignoreUrls).permitAll();
                            }
                            // 其他请求都需要认证
                            requestMatcherRegistry.anyRequest().authenticated();
                        }
                )
                .exceptionHandling(configurer -> configurer
                        .authenticationEntryPoint(new MyAuthenticationEntryPoint()) // 未认证异常处理器
                        .accessDeniedHandler(new MyAccessDeniedHandler()) // 无权限访问异常处理器
                )

                // 禁用默认的 Spring Security 特性（默认HTTP session 有状态），适用于前后端分离架构
                .sessionManagement(configurer ->
                        configurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS) // 无状态认证，不使用 Session
                )

                // 禁用 CSRF 防护，前后端分离无需此防护机制
                .csrf(AbstractHttpConfigurer::disable)

                // 禁用默认的表单登录功能，前后端分离采用 Token 认证方式
                .formLogin(AbstractHttpConfigurer::disable)

                // 禁用 HTTP Basic 认证，避免弹窗式登录
                .httpBasic(AbstractHttpConfigurer::disable)

                // 禁用 X-Frame-Options 响应头，允许页面被嵌套到 iframe 中
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
                // 限流过滤器
//                .addFilterBefore(new RateLimiterFilter(redisTemplate, configService), UsernamePasswordAuthenticationFilter.class)
                // 验证码校验过滤器
                .addFilterBefore(new CaptchaValidationFilter(redisTemplate, codeGenerator), UsernamePasswordAuthenticationFilter.class)
                // JWT 验证和解析过滤器
                .addFilterBefore(new JwtAuthenticationFilter(jwtTokenUtil), UsernamePasswordAuthenticationFilter.class)
        ;

        return http.build();
    }


    /**
     * 配置Web安全自定义器，以忽略特定请求路径的安全性检查。
     * 跟permitAll的区别是permitAll还是在security的框架下的请求，security还会对其进行一些处理，例如，日志记录、过滤、异常处理等
     * <p>
     * 该配置用于指定哪些请求路径不经过Spring Security过滤器链。通常用于静态资源文件。
     */
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> {
            String[] unsecuredUrls = securityProperties.getUnsecuredUrls();
            if (ArrayUtil.isNotEmpty(unsecuredUrls)) {
                web.ignoring().requestMatchers(unsecuredUrls);
            }
        };
    }

    @Bean
    public AuthenticationManager authenticationManagerBean(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                // 使用自定义的认证提供者
                .authenticationProvider(daoAuthenticationProvider())
                .build();

    }

    /**
     * 自定义认证提供者
     */
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        // 设置自定义用户服务，调用它加载数据库用户信息
        daoAuthenticationProvider.setUserDetailsService(sysUserDetailsService);
        // 校验用户提交的密码是否正确。
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

    /**
     * 密码编码器
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
