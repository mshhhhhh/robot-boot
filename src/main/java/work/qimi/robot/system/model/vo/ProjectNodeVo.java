package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 项目节点视图对象
 *
 * @author 木生火
 * @since 2025年4月3日
 */
@Getter
@Setter
@Schema(description = "项目节点视图对象")
public class ProjectNodeVo {

    @Schema(description = "节点id")
    private Long id;

    @Schema(description = "节点名")
    private String name;

    @Schema(description = "节点序号")
    private Integer sort;

    @Schema(description = "当前节点")
    private Integer currentNode;

    @Schema(description = "节点描述")
    private String description;

}
