package work.qimi.robot.system.model.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * @author 木生火
 * @since 2025-03-23
 */
@Schema(description = "资源数据分页对象")
@Getter
@Setter
public class ResourcePageVo {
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
