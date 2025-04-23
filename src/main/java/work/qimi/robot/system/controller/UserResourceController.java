package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.query.UserResourcePageQuery;
import work.qimi.robot.system.model.vo.UserResourcePageVo;
import work.qimi.robot.system.service.UserResourceService;

/**
 * (UserResource)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:26
 */
@Tag(name = "10.借用记录接口")
@RestController
@RequestMapping("/api/v1/userResource")
public class UserResourceController {

    @Resource
    private UserResourceService userResourceService;

    @Operation(summary = "获取借用记录列表")
    @GetMapping("/page")
    public PageResult<UserResourcePageVo> getAllUserResourcePage(UserResourcePageQuery userResourcePageQuery) {
        IPage<UserResourcePageVo> result = userResourceService.getAllUserResourcePage(userResourcePageQuery);
        return PageResult.success(result);
    }

//    @Operation(summary = "借用(这个接口好像没用,借用设备时候应该调发起借用审批)")
//    @PostMapping
//    public Result<?> borrowResource(@RequestBody @Valid ResourceBorrowFrom resourceBorrowFrom) {
//        boolean result = userResourceService.borrowResource(resourceBorrowFrom);
//        return Result.judge(result);
//    }

    @Operation(summary = "归还")
    @PostMapping("/{userResourceId}")
    public Result<?> returnResource(@Parameter(description = "借用记录ID") @PathVariable Long userResourceId) {
        boolean result = userResourceService.returnResource(userResourceId);
        return Result.judge(result);
    }

    @Operation(summary = "催还")
    @PostMapping("/urge/{userResourceId}")
    public Result<?> urgeReturn(@Parameter(description = "借用记录ID") @PathVariable Long userResourceId) {
        return Result.judge(userResourceService.urgeReturn(userResourceId));
    }




}

