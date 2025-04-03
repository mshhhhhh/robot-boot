package work.qimi.robot.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Log;
import work.qimi.robot.system.model.vo.VisitStatsVo;
import work.qimi.robot.system.model.vo.VisitTrendVo;

import java.time.LocalDate;

/**
 * 系统日志 服务接口
 *
 * @author 木生火
 * @since 2025年1月12日
 */
public interface LogService extends IService<Log> {

    /**
     * 获取访问趋势
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     */
    VisitTrendVo getVisitTrend(LocalDate startDate, LocalDate endDate);

    /**
     * 获取访问统计
     */
    VisitStatsVo getVisitStats();

}
