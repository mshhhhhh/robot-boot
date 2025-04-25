package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 视图对象
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Schema(description = "队长分配任务分页视图对象")
@Data
public class CaptainTaskPageVo {
    @Schema(description = "任务id")
    private Long id;

    @Schema(description = "所属项目")
    private String projectName;

    @Schema(description = "所属节点")
    private String nodeName;

    @Schema(description = "分配给谁")
    private String studentName;

    @Schema(description = "任务名")
    private String name;

    @Schema(description = "任务描述")
    private String description;

    @Schema(description = "任务状态")
    private Integer status;

    @Schema(description = "预计开始时间")
    private LocalDateTime expectedStartTime;

    @Schema(description = "实际开始时间")
    private LocalDateTime actualStartTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "完成时间")
    private LocalDateTime finishTime;


}
