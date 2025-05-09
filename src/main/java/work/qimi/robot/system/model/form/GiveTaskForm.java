package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author 木生火
 */
@Schema(description = "菜单查询对象")
@Data
public class GiveTaskForm {
    @Schema(description = "任务id")
    private Long taskId;

    @Schema(description = "项目id")
    private Long projectId;

    @Schema(description = "节点id")
    private Long nodeId;

    @Schema(description = "学生id")
    private Long studentId;

    @Schema(description = "任务描任务名称述")
    private String name;

    @Schema(description = "任务描述")
    private String description;

    @Schema(description = "预计开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime expectedStartTime;


    @Schema(description = "预计结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;



}