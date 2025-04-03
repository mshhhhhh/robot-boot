package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import work.qimi.robot.system.model.vo.ProjectNodeVo;
import work.qimi.robot.system.model.vo.UserProjectVo;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 木生火
 */
@Schema(description = "项目表单对象")
@Data
public class ProjectForm {
    @Schema(description = "项目id")
    private Long id;

    @Schema(description = "项目名")
    private String name;

    @Schema(description = "负责教师")
    private String teacherName;

    @Schema(description = "队长名")
    private String captainName;

    @Schema(description = "项目人数")
    private Integer num;

    @Schema(description = "归档时间")
    private LocalDateTime archivedTime;

    @Schema(description = "项目状态")
    private Integer status;

    @Schema(description = "立项时间")
    private LocalDateTime createTime;

    @Schema(description = "项目节点")
    private List<ProjectNodeVo> projectNodes;

    @Schema(description = "成员列表")
    private List<UserProjectVo> users;

}