package work.qimi.robot.system.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.qimi.robot.common.base.BaseEntity;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 项目节点表(ProjectNode)表实体类
 *
 * @author 木生火
 * @since 2025-03-23 11:51:00
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "ProjectNode", description = "")
public class ProjectNode extends BaseEntity {

    @Schema(description = "项目id")
    private Long projectId;

    @Schema(description = "节点名")
    private String name;

    @Schema(description = "节点序号")
    private Integer sort;

    @Schema(description = "节点描述")
    private String description;

    @Schema(description = "当前节点")
    private Integer currentNode;

    @Schema(description = "逻辑删除标识(0-未删除 1-已删除)")
    private Integer isDeleted;

}
