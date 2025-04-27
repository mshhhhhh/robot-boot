package work.qimi.robot.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.NoticeMapper;
import work.qimi.robot.system.model.entity.Notice;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.NoticeForm;
import work.qimi.robot.system.model.query.NoticePageQuery;
import work.qimi.robot.system.model.vo.UserNoticePageVo;
import work.qimi.robot.system.service.NoticeService;
import work.qimi.robot.system.service.UserService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 通知公告服务实现类
 *
 * @author Theo
 * @since 2024-08-27 10:31
 */
@Service
@RequiredArgsConstructor
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

    private final ConverterUtil converterUtil;
    @Autowired
    private UserService userService;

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
        List<Notice> records = noticePage.getRecords();
        if (records.isEmpty()) {
            return new Page<>();
        }

        List<Long> createByList = records.stream().map(Notice::getCreateBy).toList();
        // 获取创建人id对应的用户名
        Map<Long, String> map = userService.listByIds(createByList).stream().collect(Collectors.toMap(User::getId, User::getName));

        List<UserNoticePageVo> list = records.stream().map(item -> {
            UserNoticePageVo vo = new UserNoticePageVo();
            BeanUtil.copyProperties(item, vo);
            vo.setCreateName(map.get(item.getCreateBy()));
            return vo;
        }).toList();

        return new Page<UserNoticePageVo>(noticePage.getCurrent(), noticePage.getSize(), noticePage.getTotal()).setRecords(list);
    }

    /**
     * 已读/一键已读
     *
     * @param noticeId 通知公告ID
     * @return 是否成功
     */
    @Override
    public boolean readNotice(Long noticeId) {
        Notice notice = this.getById(noticeId);
        notice.setIsRead(1);
        return this.updateById(notice);
    }

    /**
     * 一键已读
     *
     * @return 是否成功
     */
    @Override
    public boolean readAll() {
        Long userId = SecurityUtils.getUserId();
        LambdaQueryWrapper<Notice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notice::getTargetUserId, userId);
        List<Notice> list = this.list(wrapper);
        if (list.isEmpty()) {
            return true;
        }
        list.forEach(item -> item.setIsRead(1));
        return this.updateBatchById(list);
    }

    /**
     * 删除通知公告
     *
     * @param idsStr 通知公告ID字符串，多个以英文逗号(,)分割
     * @return 是否成功
     */
    @Override
    public boolean deleteNotices(String idsStr) {
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的数据为空");
        // 逻辑删除
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return this.removeByIds(ids);
    }

    /**
     * 发送通知公告
     *
     * @param noticeForm 通知公告表单对象
     * @return 是否成功
     */
    @Override
    public boolean sendNotice(NoticeForm noticeForm) {
        Assert.isTrue(StrUtil.isNotBlank(noticeForm.getTargetUserIds()), "请选择用户");

        String[] userIds = noticeForm.getTargetUserIds().split(",");

        ArrayList<Notice> notices = new ArrayList<>();
        for (String userId : userIds) {
            Notice notice = new Notice();
            notice.setTitle(noticeForm.getTitle());
            notice.setContent(noticeForm.getContent());
            notice.setTargetUserId(Long.parseLong(userId));
            notice.setIsRead(0);
            notices.add(notice);
        }

        return this.saveBatch(notices);
    }

    @Override
    public void sendMessage(Long to, String title, String content) {
        Notice notice = new Notice();
        notice.setTitle(title);
        notice.setContent(content);
        notice.setTargetUserId(to);
        notice.setIsRead(0);
        this.updateById(notice);
    }


}
