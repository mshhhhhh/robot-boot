package work.qimi.robot.common.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import work.qimi.robot.system.service.NoticeService;

/**
 * @author 木生火
 * @since 2025年1月8日
 */
@Component
public class SendMessageUtils {

    @Autowired
    @Lazy
    private NoticeService noticeService;

    public void sendNotice(Long to, String title, String content) {
        noticeService.sendMessage(to, title, content);
    }

}
