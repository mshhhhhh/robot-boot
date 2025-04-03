package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 项目form任务信息视图对象
 *
 * @author 木生火
 * @since 2025年4月3日
 */
@Schema(description = "项目form任务信息视图对象")
@Data
public class TaskVo {

    @Schema(description = "任务名称")
    private String name;

    @Schema(description = "任务描述")
    private String description;

    @Schema(description = "任务状态")
    private Integer status;

}
