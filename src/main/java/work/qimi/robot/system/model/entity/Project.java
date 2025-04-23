package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.qimi.robot.common.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * (Project)实体类
 *
 * @author 木生火
 * @since 2025-03-16 17:16:53
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Project", description = "")
public class Project extends BaseEntity {
    @Schema(description = "教师id")
    private Long teacherId;

    @Schema(description = "队长id")
    private Long captainId;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "项目介绍")
    private String introduction;

    @Schema(description = "项目状态  0未开始,1进行中,2已归档")
    private Integer status;

    @Schema(description = "项目人数")
    private Integer num;

    @Schema(description = "逻辑删除标识(0-未删除 1-已删除)")
    private Integer isDeleted;

    @Schema(description = "归档时间")
    private LocalDateTime archivedTime;

    @Schema(description = "启动时间")
    private LocalDateTime startTime;


}

