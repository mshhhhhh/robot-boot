package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * @author 木生火
 * @since 2025-03-16 20:44:19
 */
@Schema(description = "团队数据分页对象")
@Getter
@Setter
public class TeamPageVo {
    @Schema(description = "团队名称")
    private String name;

//    @Schema(description = "团队介绍")
//    private String introduction;

    @Schema(description = "带队教师")
    private String teacherName;

    @Schema(description = "项目数量")
    private Integer projectNum;

    @Schema(description = "团队人数")
    private Integer userNum;
}
