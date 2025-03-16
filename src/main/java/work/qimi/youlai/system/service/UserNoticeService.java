package work.qimi.youlai.system.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.system.model.dto.NoticePageQuery;
import work.qimi.youlai.system.model.entity.UserNotice;
import work.qimi.youlai.system.model.vo.NoticePageVO;
import work.qimi.youlai.system.model.vo.UserNoticePageVO;

/**
 * 用户公告状态服务类
 *
 * @author 木生火
 * @since 2024-08-28 16:56
 */
public interface UserNoticeService extends IService<UserNotice> {


    /**
     * 分页获取我的通知公告
     * @param page 分页对象
     * @param queryParams 查询参数
     * @return 我的通知公告分页列表
     */
    IPage<UserNoticePageVO> getMyNoticePage(Page<NoticePageVO> page, NoticePageQuery queryParams);
}
