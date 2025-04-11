package work.qimi.robot.system.model.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 木生火
 * @since 2025-03-23
 */
@Schema(description = "借用记录分页对象")
@Getter
@Setter
public class UserResourcePageVo {

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "负责老师")
    private String teacherName;

    @Schema(description = "学号")
    private String username;

    @Schema(description = "设备名称")
    private String resourceName;

    @Schema(description = "借用数量")
    private Integer borrowNum;

    @Schema(description = "借用原因")
    private Integer borrowReason;

    @Schema(description = "预计归还时间")
    private LocalDateTime expectedReturnTime;

    @Schema(description = "实际归还时间")
    private LocalDateTime actualReturnTime;

    @Schema(description = "借用状态")
    private Integer isReturn;

    @Schema(description = "是否是消耗品")
    private Boolean isSupplies;

    @Schema(description = "借用时间")
    private LocalDateTime createTime;

}
