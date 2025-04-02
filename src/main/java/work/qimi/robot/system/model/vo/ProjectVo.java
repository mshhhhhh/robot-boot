package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;


/**
 * @author 木生火
 */
@Schema(description = "用户form中的项目列表视图对象")
@Getter
@Setter
public class ProjectVo {
//    @Schema(description = "项目id")
//    private String id;

    @Schema(description = "项目名")
    private String name;

    @Schema(description = "负责教师")
    private String teacherName;

    @Schema(description = "项目人数")
    private Integer num;

//    @Schema(description = "项目进度")
//    private String progress;

    @Schema(description = "项目状态")
    private String status;

    @Schema(description = "立项时间")
    private String createTime;
}
