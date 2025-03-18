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
@Schema(description = "用户信息分页查询对象")
public class UserPageQuery extends BasePageQuery {
    @Schema(description = "项目名")
    private String name;

    @Schema(description = "负责教师")
    private String teacherName;

    @Schema(description = "项目人数")
    private String num;

    @Schema(description = "项目进度")
    private String progress;

    @Schema(description = "项目状态")
    private String status;

    @Schema(description = "立项时间")
    private String createTime;
}
