//package work.qimi.youlai.system.handler;
//
//import com.xxl.job.core.context.XxlJobHelper;
//import com.xxl.job.core.handler.annotation.XxlJob;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//import work.qimi.youlai.common.utils.EmailService;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//
//@Slf4j
//@Component
//public class EmailJob {
//    @Autowired
//    private EmailService emailService;
//
//    @XxlJob("sendMail")
//    public void sendMailByXxlJob() {
//        log.info("【XXL-Job】开始执行邮件发送任务");
//
//        String jobParam = XxlJobHelper.getJobParam();
//
//        // 收件人列表
//        String[] split = jobParam.split(",");
//
//        // 邮件主题
//        String subject = "你好,我是测试邮件的标题";
//
//        // 邮件正文内容（支持 HTML）
//        String content = "你好,我是测试邮件的内容,当前时间:" + LocalDateTime.now();
//
//        // 发送邮件
//        for (String s : split) {
//            log.info("【XXL-Job】开始发送邮件给:{}", s);
//            emailService.sendEmail(s, subject, content);
//        }
//
//        XxlJobHelper.log("邮件发送任务执行完毕");
//    }
//}
