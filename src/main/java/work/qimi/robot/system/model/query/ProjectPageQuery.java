package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

/**
 * @author 木生火
 * @since 2025-03-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "项目信息分页查询对象")
public class ProjectPageQuery extends BasePageQuery {
    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "教师名称")
    private Long teacherId;
}
