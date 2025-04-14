package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

import java.time.LocalDate;
import java.util.List;

/**
 * @author 木生火
 * @since 2025-04-09 15点53分
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "借用记录分页查询对象")
public class UserResourcePageQuery extends BasePageQuery {

    @Schema(description = "设备id")
    private Long resourceId;

    @Schema(description = "状态  0未归还1已归还2无需归还")
    private Integer status;

    @Schema(description = "开始/结束时间")
    private List<LocalDate> times;


}
