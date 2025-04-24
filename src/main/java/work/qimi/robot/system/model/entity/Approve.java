package work.qimi.robot.system.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import work.qimi.robot.common.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * (Approve)实体类
 *
 * @author mushenghuo
 * @since 2025-04-15 09:35:09
 */
@TableName("sys_approve")
@Data
public class Approve extends BaseEntity {

    /**
     * 设备id
     */
    private Long resourceId;
    /**
     * 申请人id
     */
    private Long userId;
    /**
     * 当前审批人id
     */
    private Long approverId;
    /**
     * 项目id
     */
    private Long projectId;
    /**
     * 审批类型(
     * 0管理员看到设备审批记录/
     * 1教师的人员流动审批/
     * 2教师的设备借用审批/
     * 3教师的项目成员审批/
     * 4学生的被老师邀请进项目的审批
     * 5学生自己看的设备借用记录/
     * 6学生自己看的申请进团队的审批
     * 7学生自己看的申请进项目的审批
     * )
     */
    private Integer type;
    /**
     * 审批标题
     */
    private String title;
    /**
     * 审批状态 0审批中/1审批通过/2审批拒绝
     */
    private Integer status;
    /**
     * 借用天数
     */
    private Integer days;
    /**
     * 借用数量
     */
    private Integer num;
    /**
     * 申请说明
     */
    private String applyReason;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    /**
     * 逻辑删除标识(0-未删除 1-已删除)
     */
    private Integer isDeleted;

    /**
     * 拒绝理由
     */
    private String rejectReason;

}

