package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import work.qimi.robot.common.base.BasePageQuery;

/**
 * @author 木生火
 */
@Schema(description = "菜单查询对象")
@Data
public class TeacherPageQuery extends BasePageQuery {

    @Schema(description = "教师名称")
    private String name;

}