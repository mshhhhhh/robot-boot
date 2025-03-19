package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

/**
 * @author 木生火
 * @since 2025-03-16 20:50:11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description ="用户信息分页查询对象")
public class UserPageQuery extends BasePageQuery {
    @Schema(description = "用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "老师/学生  0/1???????????")
    private Integer flag;
}
