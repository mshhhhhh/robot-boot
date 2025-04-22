package work.qimi.robot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 木生火
 */
@Schema(description = "发起审批表单对象")
@Data
public class NoticeForm {
    @Schema(description = "通知标题")
    private String title;

    @Schema(description = "通知内容")
    private String content;

    @Schema(description = "目标用户ID集合,用英文逗号分隔")
    private String targetUserIds;


}
