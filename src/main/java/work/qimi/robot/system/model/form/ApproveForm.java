package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author 木生火
 */
@Schema(description = "发起审批表单对象")
@Data
public class ApproveForm {

    @Schema(description = "设备id")
    private Long resourceId;

    @Schema(description = "项目id")
    private Long projectId;

    @Schema(description = "申请加入教师id")
    private Long teacherId;

    @Schema(description = "被邀请的学生id")
    private Long studentId;

    @Schema(description = "审批类型(0管理员看到设备审批记录/1教师的人员流动审批/2教师的设备借用审批/3教师的项目成员审批/4学生的被老师邀请进项目的审批)")
    private Integer type;

    @Schema(description = "借用天数")
    private Integer days;

    @Schema(description = "借用数量")
    private Integer num;

    @Schema(description = "申请说明")
    @NotNull(message = "申请说明不能为空")
    private String applyReason;



}
