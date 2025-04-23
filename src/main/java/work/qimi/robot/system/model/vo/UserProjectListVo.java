package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 项目form用户信息视图对象
 *
 * @author 木生火
 * @since 2025年4月23日
 */
@Schema(description = "项目form用户信息视图对象")
@Data
public class UserProjectListVo {
    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "性别")
    private Boolean gender;

    @Schema(description = "是否是队长 0不是/1是")
    private Boolean isCaptain;

}
