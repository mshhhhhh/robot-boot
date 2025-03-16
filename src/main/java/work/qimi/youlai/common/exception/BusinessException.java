package work.qimi.youlai.common.exception;

import lombok.Getter;
import org.slf4j.helpers.MessageFormatter;
import work.qimi.youlai.common.result.ResultCode;

/**
 * 自定义业务异常
 *
 * @author 木生火
 */
@Getter
public class BusinessException extends RuntimeException {

    public ResultCode resultCode;

    public BusinessException(ResultCode errorCode) {
        super(errorCode.getMsg());
        this.resultCode = errorCode;
    }

    public BusinessException(String message, Object... args) {
        super(formatMessage(message, args));
    }

    private static String formatMessage(String message, Object... args) {
        // message 是一个格式化字符串，里面可以包含占位符（例如 {}），这些占位符会被 args 数组中的元素替换
        return MessageFormatter.arrayFormat(message, args).getMessage();
    }
}
