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
     * 审批类型(0借用/1申请加入老师/2申请项目)
     */
    private Integer type;
    /**
     * 审批标题
     */
    private String title;
    /**
     * 审批状态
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

}

