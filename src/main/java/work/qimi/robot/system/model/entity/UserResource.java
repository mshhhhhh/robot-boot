package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.qimi.robot.common.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * (UserResource)实体类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "UserResource", description = "")
public class UserResource extends BaseEntity {

    @Schema(description = "资源id")
    private Long resourceId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "审批教师id")
    private Long teacherId;

    @Schema(description = "预计归还时间")
    private LocalDateTime expectedReturnTime;

    @Schema(description = "实际归还时间")
    private LocalDateTime actualReturnTime;

    @Schema(description = "是否归还")
    private Integer isReturn;

    @Schema(description = "借用数量")
    private Integer borrowNum;

    @Schema(description = "借用原因")
    private Integer borrowReason;

    @Schema(description = "是否删除（0: 未删除, 1: 已删除）")
    private Integer isDeleted;


}

