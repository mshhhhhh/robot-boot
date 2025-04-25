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
@Schema(description = "队长分配任务信息分页查询对象")
public class CaptainTaskPageQuery extends BasePageQuery {

    @Schema(description = "任务名")
    private String name;

    @Schema(description = "项目id")
    private Long projectId;

//    @Schema(description = "学生id")
//    private Long studentId;

}
