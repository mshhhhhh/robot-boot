package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * (Team)实体类
 *
 * @author 木生火
 * @since 2025-03-16 17:14:41
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Team", description = "")
public class Team implements Serializable {

    private static final long serialVersionUID = -90542859351356338L;
    
    @Schema(description = "${column.comment}")
    private Long id;
    
    @Schema(description = "教师id")
    private Long userId;
    
    @Schema(description = "团队名称")
    private String name;
    
    @Schema(description = "团队介绍")
    private String introduce;
    
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
    
    @Schema(description = "逻辑删除(0: 未删除, 1: 已删除)")
    private Integer isDeleted;
    

}

