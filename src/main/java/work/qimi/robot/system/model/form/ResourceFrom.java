package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * @author 木生火
 * @since 2025-04-02 21:52:56
 */

@Schema(description = "资源数据视图对象")
@Getter
@Setter
public class ResourceFrom {
    @Schema(description = "设备id")
    private Long id;

    @Schema(description = "设备名称")
    private String name;

    @Schema(description = "存放位置")
    private String location;

    @Schema(description = "设备数量")
    private Integer number;

    @Schema(description = "剩余数量")
    private Integer remainNum;

    @Schema(description = "是否是消耗品")
    private Boolean isSupplies;

    @Schema(description = "录入时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
