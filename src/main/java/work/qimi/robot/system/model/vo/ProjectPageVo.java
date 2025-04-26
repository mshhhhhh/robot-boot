package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


/**
 * @author 木生火
 */
@Schema(description = "项目分页数据视图对象")
@Getter
@Setter
public class ProjectPageVo {
    @Schema(description = "项目id")
    private Long id;

    @Schema(description = "项目名")
    private String name;

    @Schema(description = "负责教师")
    private String teacherName;

    @Schema(description = "项目人数")
    private Integer num;

    @Schema(description = "归档时间")
    private LocalDateTime archivedTime;

    @Schema(description = "启动时间")
    private LocalDateTime startTime;

    @Schema(description = "项目状态")
    private Integer status;

    @Schema(description = "立项时间")
    private LocalDateTime createTime;

    @Schema(description = "项目进度")
    private Float process;

    @Schema(description = "项目介绍")
    private String introduction;
}
