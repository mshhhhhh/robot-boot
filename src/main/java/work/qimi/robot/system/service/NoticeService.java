package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.system.model.form.NoticeForm;
import work.qimi.robot.system.model.query.NoticePageQuery;
import work.qimi.robot.system.model.entity.Notice;
import work.qimi.robot.system.model.vo.UserNoticePageVo;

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
    IPage<UserNoticePageVo> getMyNoticePage(NoticePageQuery queryParams);

    /**
     * 已读/一键已读
     *
     * @param noticeId 通知公告ID
     * @return 是否成功
     */
    boolean readNotice(Long noticeId);

    /**
     * 一键已读
     *
     * @return 是否成功
     */
    boolean readAll();

    /**
     * 删除通知公告
     *
     * @param ids 通知公告ID字符串，多个以英文逗号(,)分割
     * @return 是否成功
     */
    boolean deleteNotices(String ids);

    /**
     * 发送通知公告
     *
     * @param noticeForm 通知公告表单对象
     * @return 是否成功
     */
    boolean sendNotice(@Valid NoticeForm noticeForm);

    /**
     * 发消息
     * @param to 给谁
     * @param title 标题
     * @param content 内容
     */
    void sendMessage(Long to, String title, String content);
}
