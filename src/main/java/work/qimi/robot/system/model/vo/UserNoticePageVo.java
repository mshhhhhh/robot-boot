package work.qimi.robot.system.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户公告VO
 *
 * @author 木生火
 * @since 2025年1月12日 22点22分
 */
@Data
@Schema(description = "用户公告VO")
public class UserNoticePageVo {

    @Schema(description = "通知ID")
    private Long id;

    @Schema(description = "通知标题")
    private String title;

    @Schema(description = "通知内容")
    private String content;

    @Schema(description = "已读未读")
    private Boolean isRead;

    @Schema(description = "发布人姓名")
    private String createName;

    @Schema(description = "发布时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime createTime;


}
