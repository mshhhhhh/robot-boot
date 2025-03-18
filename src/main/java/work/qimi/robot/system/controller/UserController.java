package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.enums.LogModuleEnum;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserInfoVO;
import work.qimi.robot.system.model.vo.UserPageVO;
import work.qimi.robot.system.model.vo.UserProfileVO;
import work.qimi.robot.system.service.UserService;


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

    @Operation(summary = "获取用户分页信息")
    @GetMapping("/list")
//    @Log(value = "获取当前登录用户信息", module = LogModuleEnum.USER)
    public PageResult<UserPageVO> getUserPageInfo(UserPageQuery query) {
        IPage<UserPageVO> result = userService.getUserPageInfo(query);
        return PageResult.success(result);
    }

    @Operation(summary = "获取个人中心用户信息")
    @GetMapping("/profile")
//    @Log(value = "获取个人中心用户信息", module = LogModuleEnum.USER)
    public Result<UserProfileVO> getUserProfile() {
        Long userId = SecurityUtils.getUserId();
        UserProfileVO userProfile = userService.getUserProfile(userId);
        return Result.success(userProfile);
    }

}

