package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 木生火
 */
@Schema(description = "忘记密码表单对象")
@Data
public class EmailForm {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "验证码")
    private String code;

    @Schema(description = "新密码")
    private String password;

}