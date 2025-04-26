package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import work.qimi.robot.system.model.vo.ProjectNodeVo;

import java.util.List;

/**
 * @author 木生火
 */
@Schema(description = "项目节点表单对象")
@Data
public class StartProjectForm {

    @Schema(description = "项目节点")
    private List<ProjectNodeVo> projectNodes;

}