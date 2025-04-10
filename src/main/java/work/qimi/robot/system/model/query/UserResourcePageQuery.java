package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

/**
 * @author 木生火
 * @since 2025-04-09 15点53分
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "借用记录分页查询对象")
public class UserResourcePageQuery extends BasePageQuery {


}
