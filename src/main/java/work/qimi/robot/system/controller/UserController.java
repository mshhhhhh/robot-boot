package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.UserForm;
import work.qimi.robot.system.model.form.UserRegisterForm;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserInfoVo;
import work.qimi.robot.system.model.vo.UserPageVo;
import work.qimi.robot.system.model.vo.UserProfileVo;
import work.qimi.robot.system.service.UserService;

import java.util.List;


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


    @Operation(summary = "获取当前登录用户信息")
    @GetMapping("/me")
//    @Log(value = "获取当前登录用户信息", module = LogModuleEnum.USER)
    public Result<UserInfoVo> getCurrentUserInfo() {
        UserInfoVo userInfoVO = userService.getCurrentUserInfo();
        return Result.success(userInfoVO);
    }

    @Operation(summary = "获取用户分页信息")
    @GetMapping("/page")
//    @Log(value = "获取当前登录用户信息", module = LogModuleEnum.USER)
    public PageResult<UserPageVo> getUserPageInfo(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) List<String> times,
            @RequestParam(required = false) Integer teacherId,
            @RequestParam(required = false) Integer roleId,
            @RequestParam(required = false) Integer flag,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize
    ) {
        UserPageQuery query = new UserPageQuery();
        query.setUsername(username);
        query.setName(name);
        query.setStatus(status);
        query.setTimes(times);
        query.setTeacherId(teacherId);
        query.setRoleId(roleId);
        query.setFlag(flag);
        query.setPageNum(pageNum);
        query.setPageSize(pageSize);
        IPage<UserPageVo> result = userService.getUserPageInfo(query);
        return PageResult.success(result);
    }

    @Operation(summary = "获取个人中心用户信息")
    @GetMapping("/profile")
//    @Log(value = "获取个人中心用户信息", module = LogModuleEnum.USER)
    public Result<UserProfileVo> getUserProfile() {
        Long userId = SecurityUtils.getUserId();
        UserProfileVo userProfile = userService.getUserProfile(userId);
        return Result.success(userProfile);
    }

    @Operation(summary = "用户表单数据")
    @GetMapping("/{userId}/form")
//    @Log(value = "用户表单数据", module = LogModuleEnum.USER)
    public Result<UserForm> getUserForm(
            @Parameter(description = "用户ID") @PathVariable Long userId
    ) {
        UserForm formData = userService.getUserFormData(userId);
        return Result.success(formData);
    }

    @Operation(summary = "注册用户")
    @PostMapping
    public Result<?> saveUser(
            @RequestBody @Valid UserRegisterForm userRegisterForm
    ) {
        boolean result = userService.saveUser(userRegisterForm);
        return Result.judge(result);
    }

    @Operation(summary = "修改用户")
    @PutMapping(value = "/{userId}")
    @PreAuthorize("@ss.hasPerm('sys:user:edit')")
//    @Log(value = "修改用户", module = LogModuleEnum.USER)
    public Result<Void> updateUser(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @RequestBody @Valid UserForm userForm
    ) {
        boolean result = userService.updateUser(userId, userForm);
        return Result.judge(result);
    }

    @Operation(summary = "删除用户")
    @DeleteMapping("/{ids}")
//    @PreAuthorize("@ss.hasPerm('sys:user:delete')")
//    @Log(value = "删除用户", module = LogModuleEnum.USER)
    public Result<Void> deleteUsers(
            @Parameter(description = "用户ID，多个以英文逗号(,)分割") @PathVariable String ids
    ) {
        boolean result = userService.deleteUsers(ids);
        return Result.judge(result);
    }

    @Operation(summary = "修改用户状态")
    @PatchMapping(value = "/{userId}/status")
//    @Log(value = "修改用户状态", module = LogModuleEnum.USER)
    public Result<Void> updateUserStatus(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @Parameter(description = "用户状态(1:启用;0:禁用)") @RequestParam Integer status
    ) {
        boolean result = userService.update(new LambdaUpdateWrapper<User>()
                .eq(User::getId, userId)
                .set(User::getStatus, status)
        );
        return Result.judge(result);
    }


    @Operation(summary = "教师下拉列表")
    @GetMapping("/teachers")
    public Result<List<Option<Long>>> listTeacherOptions() {
        List<Option<Long>> list = userService.listTeacherOptions();
        return Result.success(list);
    }


    @Operation(summary = "重置用户密码")
    @PutMapping(value = "/{userId}/password/reset")
    public Result<?> resetPassword(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @RequestParam String password
    ) {
        boolean result = userService.resetPassword(userId, password);
        return Result.judge(result);
    }


}

