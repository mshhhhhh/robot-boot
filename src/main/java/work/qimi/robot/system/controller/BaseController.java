//package work.qimi.robot.system.controller;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//
//public abstract class BaseController {
//
//
//    @Autowired
//    protected HttpServletRequest request;
//
//    /**
//     * 获取请求中的token
//     *
//     */
//    protected String getToken() {
//        return request.getHeader("token") == null ? "" : request.getHeader("token");
//    }
//
//
//    /**
//     * 获取请求中的userId
//     */
//    protected Long getUserId() {
//        String userId = request.getAttribute(DemonConstants.Log.SENDER_ID) == null ? "" : request.getAttribute(DemonConstants.Log.SENDER_ID).toString();
//        if (userId.isEmpty()) {
//            return 0L;
//        }
//        return Long.parseLong(userId);
//    }
//
//    /*
//     * 获取请求中的userAgent
//     * */
//    protected String getUserUserAgent() {
//        return request.getHeader("User-Agent");
//    }
//
//    protected String getIp() {
//        return request.getRemoteAddr();
//    }
//
//}