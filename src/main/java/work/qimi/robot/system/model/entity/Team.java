package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.qimi.robot.common.base.BaseEntity;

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
public class Team extends BaseEntity {
    
    @Schema(description = "教师id")
    private Long userId;
    
    @Schema(description = "团队名称")
    private String name;
    
    @Schema(description = "团队介绍")
    private String introduction;

    @Schema(description = "项目数量")
    private Integer projectNum;

    @Schema(description = "团队人数")
    private Integer userNum;

    @Schema(description = "逻辑删除(0: 未删除, 1: 已删除)")
    private Integer isDeleted;
    

}

