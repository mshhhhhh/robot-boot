package work.qimi.robot.system.model.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;
import work.qimi.robot.common.base.BaseEntity;

import java.io.Serializable;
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
     * 任务名称
     */
    private String name;

    /**
     * 任务描述
     */
    private String description;

    /**
     * 任务状态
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

}

