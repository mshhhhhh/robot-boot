package work.qimi.youlai.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.dto.NoticePageQuery;
import work.qimi.youlai.system.model.entity.UserNotice;
import work.qimi.youlai.system.model.vo.NoticePageVO;
import work.qimi.youlai.system.model.vo.UserNoticePageVO;
import org.apache.ibatis.annotations.Param;

/**
 * 用户公告状态Mapper接口
 *
 * @author 木生火
 * @since 2025年1月12日
 */
@Mapper
public interface UserNoticeMapper extends BaseMapper<UserNotice> {
    /**
     * 分页获取我的通知公告
     * @param page 分页对象
     * @param queryParams 查询参数
     * @return 通知公告分页列表
     */
    IPage<UserNoticePageVO> getMyNoticePage(Page<NoticePageVO> page, @Param("queryParams") NoticePageQuery queryParams);
}
