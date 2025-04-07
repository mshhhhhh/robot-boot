package work.qimi.robot.system.model.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import work.qimi.robot.common.base.BasePageQuery;

import java.time.LocalDateTime;

/**
 * @author 木生火
 * @since 2025-03-16 20:50:11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "用户信息分页查询对象")
public class UserPageQuery extends BasePageQuery {
    @Schema(description = "用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "状态 0禁用/1启用")
    private Integer status;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "教师id")
    private Integer teacherId;

    @Schema(description = "0管理员/1老师/2学生")
    private Integer flag;
}
