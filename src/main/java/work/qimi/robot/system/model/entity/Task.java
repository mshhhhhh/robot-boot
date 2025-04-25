package work.qimi.robot.system.model.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import work.qimi.robot.common.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * (Task)表实体类
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:43
 */
@TableName("sys_task")
@Getter
@Setter
public class Task  extends BaseEntity {

    /**
     * 学生id
     */
    private Long userId;

    /**
     * 项目id
     */
    private Long projectId;


    /**
     * 节点id
     */
    private Long nodeId;

    /**
     * 任务名称
     */
    private String name;

    /**
     * 任务描述
     */
    private String description;

    /**
     * 任务状态(0未开始/1进行中/2已完成)
     */
    private Integer status;

    /**
     * 附件
     */
    private String attachment;

    /**
     * 是否删除(0-否 1-是)
     */
    private Integer isDeleted;

    @Schema(description = "预计开始时间")
    private LocalDateTime expectedStartTime;

    @Schema(description = "实际开始时间")
    private LocalDateTime actualStartTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "完成时间")
    private LocalDateTime finishTime;

}

