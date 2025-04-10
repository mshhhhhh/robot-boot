package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/**
 * @author 木生火
 */
@Schema(description = "用户表单对象")
@Data
public class UserRegisterForm {

    @Schema(description="用户名")
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description="密码")
    @NotBlank(message = "密码不能为空")
    private String password;

    @Schema(description="姓名")
    @NotBlank(message = "姓名不能为空")
    private String name;

    @Schema(description="手机号码")
    @Pattern(regexp = "^$|^1(3\\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\\d|9[0-35-9])\\d{8}$", message = "手机号码格式不正确")
    @NotBlank(message = "手机号码不能为空")
    private String mobile;

    @Schema(description="性别")
    @NotNull(message = "性别不能为空")
    private Integer gender;

    @Schema(description="用户头像")
    private String avatar;

    @Schema(description="邮箱")
    @NotBlank(message = "邮箱不能为空")
    private String email;

    @Schema(description="个人简介")
    private String introduction;

    @Schema(description="学院")
    @NotBlank(message = "学院不能为空")
    private String institute;

    @Schema(description="专业")
    @NotBlank(message = "专业不能为空")
    private String major;

    @Schema(description="班级")
    private String grade;

}
