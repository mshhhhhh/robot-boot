package work.qimi.robot.system.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;


/**
 * @author 木生火
 */
@Schema(description = "项目分页数据视图对象")
@Getter
@Setter
public class ProjectPageVo {

    @Schema(description = "字典名称")
    private String name;
}
