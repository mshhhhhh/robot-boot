package work.qimi.youlai.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.system.model.dto.NoticePageQuery;
import work.qimi.youlai.system.model.entity.Notice;
import work.qimi.youlai.system.model.vo.UserNoticePageVO;

/**
 * 通知公告服务类
 *
 * @author 木生火
 * @since 2025年1月12日
 */
public interface NoticeService extends IService<Notice> {

    /**
     * 获取我的通知公告分页列表
     *
     * @param queryParams 查询参数
     * @return 通知公告分页列表
     */
    IPage<UserNoticePageVO> getMyNoticePage(NoticePageQuery queryParams);
}
