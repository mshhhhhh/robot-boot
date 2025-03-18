package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户飞人信息视图对象
 *
 * @author 木生火
 * @since 2025年3月18日
 */
@Schema(description = "用户分页视图对象")
@Data
public class UserProfileVO {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "性别")
    private String gender;

    @Schema(description = "个人简介")
    private String introduction;

    @Schema(description = "学院")
    private String institute;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "年级")
    private String grade;
}
