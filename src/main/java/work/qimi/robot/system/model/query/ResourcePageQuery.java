package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

import java.time.LocalDate;
import java.util.List;

/**
 * @author 木生火
 * @since 2025-03-16 20:50:11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description ="资源信息分页查询对象")
public class ResourcePageQuery extends BasePageQuery {

    @Schema(description = "设备名称")
    private String name;

    @Schema(description = "是否为消耗品")
    private Boolean isSupplies;

    @Schema(description = "开始/结束时间")
    private List<LocalDate> times;


}
