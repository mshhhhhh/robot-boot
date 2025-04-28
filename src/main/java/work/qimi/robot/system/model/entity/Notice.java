package work.qimi.robot.system.model.entity;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import work.qimi.robot.common.base.BaseEntity;

/**
 * 通知公告实体对象
 *
 * @author 木生火
 * @since 2025年1月12日
 */
@Getter
@Setter
@TableName("sys_notice")
public class Notice extends BaseEntity {


    /**
     * 通知标题
     */
    private String title;
    /**
     * 通知内容
     */
    private String content;

    /**
     * 目标用户ID
     */
    private Long targetUserId;

    /**
     * 是否已读 0-未读 1-已读
     */
    private Integer isRead;

    /**
     * 创建人ID
     */
    @TableField(fill = FieldFill.INSERT)
    private Long createBy;

    /**
     * 更新人ID
     */
    @TableField(fill = FieldFill.UPDATE)
    private Long updateBy;

    /**
     * 逻辑删除标识(0-未删除 1-已删除)
     */
    private Integer isDeleted;
}
