package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * @author 木生火
 * @since 2025年4月15日
 */
@Schema(description = "审批分页对象")
@Getter
@Setter
public class ApprovePageVo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "设备")
    private String resourceName;


    @Schema(description = "项目名")
    private String projectName;

    @Schema(description = "审批标题")
    private String title;

    @Schema(description = "审批状态")
    private Integer status;

    @Schema(description = "借用天数")
    private Integer days;

    @Schema(description = "借用设备总数")
    private Integer num;

    @Schema(description = "申请说明")
    private String applyReason;

    @Schema(description = "请求时间")
    private LocalDateTime createTime;


    @Schema(description = "申请人")
    private String name;

    @Schema(description = "申请人avatar")
    private String avatar;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "负责教师")
    private String teacherName;

    @Schema(description = "学号")
    private String username;

}