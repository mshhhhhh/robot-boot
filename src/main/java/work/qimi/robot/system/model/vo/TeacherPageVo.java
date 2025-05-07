package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 字典数据项分页VO
 *
 * @author 木生火
 * @since 2025年3月22日
 */
@Schema(description = "字典数据分页对象")
@Getter
@Setter
public class TeacherPageVo {

    @Schema(description = "教师id")
    private Long id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "性别((1-男 2-女 0-保密)")
    private Integer gender;

    @Schema(description = "个人介绍")
    private String introduction;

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

    @Schema(description = "成员列表")
    private List<StudentVo> members;


}