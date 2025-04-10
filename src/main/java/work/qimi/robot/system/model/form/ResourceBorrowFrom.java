package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * @author 木生火
 * @since 2025-04-09
 */

@Schema(description = "资源数据视图对象")
@Getter
@Setter
public class ResourceBorrowFrom {
    @Schema(description = "资源id")
    private Long resourceId;

    @Schema(description = "预计归还时间")
    private LocalDateTime expectedReturnTime;

    @Schema(description = "借用数量")
    private Integer borrowNum;

    @Schema(description = "借用原因")
    private Integer borrowReason;

}
