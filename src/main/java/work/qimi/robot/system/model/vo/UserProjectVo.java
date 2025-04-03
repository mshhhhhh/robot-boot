package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 项目form用户信息视图对象
 *
 * @author 木生火
 * @since 2025年4月3日
 */
@Schema(description = "项目form用户信息视图对象")
@Data
public class UserProjectVo {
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

    @Schema(description = "此用户对应的这个项目的任务")
    private List<TaskVo> tasks;


}
