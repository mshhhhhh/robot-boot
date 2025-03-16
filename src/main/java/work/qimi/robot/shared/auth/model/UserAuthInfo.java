package work.qimi.robot.shared.auth.model;

import lombok.Data;

import java.util.Set;

/**
 * 用户认证信息
 *
 * @author 木生火
 */
@Data
public class UserAuthInfo {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 状态（1:启用；0:禁用）
     */
    private Integer status;

    /**
     * 部门ID
     */
//    private Long deptId;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 数据权限范围，用于控制用户可以访问的数据级别
     */
    private Integer dataScope;


//    以上是SysUserDetails需要的

    /**
     * 用户所属的角色集合
     */
    private Set<String> roles;


    /**
     * 昵称
     */
    private String nickname;
}
