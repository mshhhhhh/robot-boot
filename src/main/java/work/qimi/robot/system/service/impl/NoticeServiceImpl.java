package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.NoticeMapper;
import work.qimi.robot.system.model.entity.Notice;
import work.qimi.robot.system.model.query.NoticePageQuery;
import work.qimi.robot.system.model.vo.UserNoticePageVo;
import work.qimi.robot.system.service.NoticeService;
import work.qimi.robot.system.service.UserNoticeService;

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
    private final ConverterUtil converterUtil;

    /**
     * 获取当前登录用户的通知公告列表
     *
     * @param query 查询参数
     * @return 通知公告分页列表
     */
    @Override
    public IPage<UserNoticePageVo> getMyNoticePage(NoticePageQuery query) {
        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();

        Page<Notice> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Notice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notice::getTargetUserId, userId);
        wrapper.eq(query.getIsRead() != null, Notice::getIsRead, query.getIsRead());
        wrapper.like(query.getTitle() != null, Notice::getTitle, query.getTitle());
        if (query.getTimes() != null && query.getTimes().size() == 2) {
            wrapper.between(Notice::getCreateTime, query.getTimes().get(0), query.getTimes().get(1));
        }
        wrapper.orderByDesc(Notice::getCreateTime);

        Page<Notice> noticePage = this.page(page, wrapper);
        if (noticePage.getRecords().isEmpty()) {
            return new Page<>();
        }

        return converterUtil.convertPage(noticePage, UserNoticePageVo.class);
    }

}
