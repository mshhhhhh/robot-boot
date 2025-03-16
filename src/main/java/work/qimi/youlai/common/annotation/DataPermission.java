package work.qimi.youlai.common.annotation;

import java.lang.annotation.*;

/**
 * 数据权限注解
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DataPermission {

    /**
     * 数据权限 {@link com.baomidou.mybatisplus.extension.plugins.inner.DataPermissionInterceptor}
     * DataPermissionInterceptor是 MyBatis-Plus 提供的一个内置拦截器，用于实现 数据权限控制。
     * 通过该拦截器，开发者可以在数据库查询的过程中，自动地将一些特定的权限条件（如用户所在部门、角色等）注入到查询条件中，
     * 以确保用户只能查看自己有权限的数据。
     */
    String deptAlias() default "";

    String deptIdColumnName() default "dept_id";

    String userAlias() default "";

    String userIdColumnName() default "create_by";

}

