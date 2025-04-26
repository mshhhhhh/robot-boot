package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Set;

/**
 * 用户登录视图对象
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Schema(description ="当前登录用户视图对象")
@Data
public class UserInfoVo {

    @Schema(description="用户ID")
    private Long userId;

    @Schema(description="教师ID")
    private Long teacherId;

    @Schema(description="用户名")
    private String username;

    @Schema(description="姓名")
    private String name;

    @Schema(description="头像地址")
    private String avatar;

    @Schema(description="用户角色编码集合")
    private Set<String> roles;

    @Schema(description="用户权限标识集合")
    private Set<String> perms;

}
