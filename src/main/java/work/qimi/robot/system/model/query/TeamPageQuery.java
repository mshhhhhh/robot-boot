package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

/**
 * @author 木生火
 * @since 2025-03-16 20:50:11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description ="团队信息分页查询对象")
public class TeamPageQuery extends BasePageQuery {
    @Schema(description = "教师id")
    private Long userId;

    @Schema(description = "团队名称")
    private Long name;
}
