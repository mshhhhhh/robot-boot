package work.qimi.youlai.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.bo.VisitCount;
import work.qimi.youlai.system.model.bo.VisitStatsBO;
import work.qimi.youlai.system.model.entity.Log;

import java.util.List;

/**
 * 系统日志数据访问层
 *
 * @author 木生火
 * @since 2025年1月12日
 */
@Mapper
public interface LogMapper extends BaseMapper<Log> {
    List<VisitCount> getPvCounts(String startDate, String endDate);

    /**
     * 统计IP数
     *
     * @param startDate 开始日期 yyyy-MM-dd
     * @param endDate   结束日期 yyyy-MM-dd
     */
    List<VisitCount> getIpCounts(String startDate, String endDate);

    /**
     * 获取浏览量(PV)统计
     */
    VisitStatsBO getPvStats();

    /**
     * 获取访问IP统计
     */
    VisitStatsBO getUvStats();
}




