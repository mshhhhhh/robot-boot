package work.qimi.youlai.system.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import work.qimi.youlai.common.result.Result;
import work.qimi.youlai.system.model.entity.User;
import work.qimi.youlai.system.model.vo.UserInfoVO;
import work.qimi.youlai.system.service.UserService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


/**
 * 用户信息表(User)表控制层
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:03
 */
@Tag(name = "02.用户接口")
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    /**
     * 服务对象
     */
    @Autowired
    private UserService userService;

    /**
     * 测试权限
     *
     * @return 字符串
     */
    @GetMapping("/a")
    @PreAuthorize("@ss.hasPerm('sys:dept:123')")
    // 如果这里跳过了认证，则不能鉴权
    public String test() {
        log.error("test");
        return "test";
    }

    @Operation(summary = "获取当前登录用户信息")
    @GetMapping("/me")
//    @Log(value = "获取当前登录用户信息", module = LogModuleEnum.USER)
    public Result<UserInfoVO> getCurrentUserInfo() {
        UserInfoVO userInfoVO = userService.getCurrentUserInfo();
        return Result.success(userInfoVO);
    }

}

