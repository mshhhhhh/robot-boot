package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

import java.time.LocalDate;
import java.util.List;

/**
 * @author 木生火
 * @since 2025年4月15日
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "审批数据项分页查询对象")
public class ApprovePageQuery extends BasePageQuery {

    @Schema(description = "审批标题")
    private String title;

    @Schema(description = "开始/结束时间")
    private List<LocalDate> times;

    @Schema(description = "页面标志 0管理员看到设备审批记录/" +
            "1教师的人员流动审批/" +
            "2教师的设备借用审批/" +
            "3教师的项目成员审批/" +
            "4学生的被老师邀请进项目的审批" )
    private Integer flag;

    @Schema(description = "审批状态(0审批中/1审批通过/2审批拒绝)")
    private Integer status;

}