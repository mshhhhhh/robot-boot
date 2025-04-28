package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 成员信息视图对象
 *
 * @author 木生火
 * @since 2025年4月3日
 */
@Schema(description = "成员信息视图对象")
@Data
public class StudentVo {
    @Schema(description = "用户id")
    private Long id;

    @Schema(description = "成员名称")
    private String name;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "联系方式")
    private String mobile;

    @Schema(description = "用户邮箱")
    private String email;

    @Schema(description = "学院")
    private String institute;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "班级")
    private String grade;

    @Schema(description = "性别((1-男 2-女 0-保密)")
    private Integer gender;

    @Schema(description = "个人介绍")
    private String introduction;


}
