package work.qimi.youlai.system.model.bo;

import lombok.Data;

/**
 * 特定日期访问统计
 *
 * @author 木生火
 * @since 2025年1月12日
 */
@Data
public class VisitCount {

    /**
     * 日期 yyyy-MM-dd
     */
    private String date;

    /**
     * 访问次数
     */
    private Integer count;
}
