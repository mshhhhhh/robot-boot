package work.qimi.robot.system.model.entity;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.qimi.robot.common.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * (Resource)实体类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Resource", description = "")
public class Resource extends BaseEntity {

    @Schema(description = "设备名称")
    private String name;

    @Schema(description = "设备数量")
    private Integer number;

    @Schema(description = "剩余数量")
    private Integer remainNum;

    @Schema(description = "存放位置")
    private String location;

    @Schema(description = "是否是消耗品")
    private Boolean isSupplies;

    @Schema(description = "创建人ID")
    @TableField(fill = FieldFill.INSERT)
    private Long createBy;

    @Schema(description = "更新人ID")
    @TableField(fill = FieldFill.UPDATE)
    private Long updateBy;

    @Schema(description = "是否删除（0: 未删除, 1: 已删除）")
    private Integer isDeleted;


}

