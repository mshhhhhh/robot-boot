package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Range;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.vo.ProjectVo;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "用户表单对象")
@Data
public class UserForm {

    @Schema(description="用户ID")
    private Long id;

    @Schema(description="用户名")
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description="姓名")
    @NotBlank(message = "姓名不能为空")
    private String name;


    @Schema(description="手机号码")
    @Pattern(regexp = "^$|^1(3\\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\\d|9[0-35-9])\\d{8}$", message = "手机号码格式不正确")
    private String mobile;

    @Schema(description="性别")
    private Integer gender;

    @Schema(description="负责教师")
    private String teacherName;

    @Schema(description="用户头像")
    private String avatar;

    @Schema(description="邮箱")
    private String email;

    @Schema(description="创建时间")
    private LocalDateTime createTime;

    @Schema(description="个人简介")
    private String introduction;

    @Schema(description="学院")
    private String institute;

    @Schema(description="专业")
    private String major;

    @Schema(description="班级")
    private String grade;

    @Schema(description="用户状态(1:正常;0:禁用)")
    @Range(min = 0, max = 1, message = "用户状态不正确")
    private Integer status;

    @Schema(description="角色ID集合")
    @NotEmpty(message = "用户角色不能为空")
    private List<Long> roleIds;

    @Schema(description="参加过的项目")
    @NotEmpty(message = "用户角色不能为空")
    private List<ProjectVo> projectList;

}
