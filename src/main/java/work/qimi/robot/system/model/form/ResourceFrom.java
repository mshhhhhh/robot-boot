package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    @NotBlank(message = "设备名称不能为空")
    private String name;

    @Schema(description = "存放位置")
    @NotNull(message = "存放位置不能为空")
    private String location;

    @Schema(description = "设备数量")
    @NotNull(message = "设备数量不能为空")
    private Integer number;

    @Schema(description = "剩余数量")
    private Integer remainNum;

    @Schema(description = "是否是消耗品")
    @NotNull(message = "是否是消耗品不能为空")
    private Boolean isSupplies;

    @Schema(description = "录入时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
