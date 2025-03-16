package work.qimi.youlai.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.qimi.youlai.core.security.util.SecurityUtils;
import work.qimi.youlai.system.mapper.NoticeMapper;
import work.qimi.youlai.system.model.dto.NoticePageQuery;
import work.qimi.youlai.system.model.vo.UserNoticePageVO;
import work.qimi.youlai.system.service.NoticeService;
import work.qimi.youlai.system.service.UserNoticeService;
import work.qimi.youlai.system.model.entity.Notice;

/**
 * 通知公告服务实现类
 *
 * @author Theo
 * @since 2024-08-27 10:31
 */
@Service
@RequiredArgsConstructor
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

    private final UserNoticeService userNoticeService;

    /**
     * 获取当前登录用户的通知公告列表
     *
     * @param queryParams 查询参数
     * @return 通知公告分页列表
     */
    @Override
    public IPage<UserNoticePageVO> getMyNoticePage(NoticePageQuery queryParams) {
        queryParams.setUserId(SecurityUtils.getUserId());
        return userNoticeService.getMyNoticePage(
                new Page<>(queryParams.getPageNum(), queryParams.getPageSize()),
                queryParams
        );
    }

}
