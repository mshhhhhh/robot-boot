package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * (Project)实体类
 *
 * @author 木生火
 * @since 2025-03-16 17:16:53
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Project", description = "")
public class Project implements Serializable {

    private static final long serialVersionUID = -10899753281287440L;

    @Schema(description = "${column.comment}")
    private Long id;

    @Schema(description = "教师id")
    private Long userId;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "项目介绍")
    private String introduce;

    @Schema(description = "项目状态")
    private String status;

    @Schema(description = "项目进度")
    private String progress;

    @Schema(description = "更新时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "逻辑删除标识(0-未删除 1-已删除)")
    private Integer isDeleted;


}

