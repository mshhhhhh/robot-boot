package work.qimi.robot.system.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.ApproveForm;
import work.qimi.robot.system.model.query.ApprovePageQuery;
import work.qimi.robot.system.model.vo.ApprovePageVo;
import work.qimi.robot.system.service.ApproveService;

/**
 * (Approve)表控制层
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:41
 */
@RestController
@RequestMapping("approve")
@Tag(name = "14.审批接口")
public class ApproveController {

    @Autowired
    private ApproveService approveService;


    @Operation(summary = "审批记录分页列表")
    @GetMapping("/page")
//    @Log( value = "字典分页列表",module = LogModuleEnum.DICT)
    public PageResult<ApprovePageVo> getApprovePage(
            ApprovePageQuery query
    ) {
        Page<ApprovePageVo> result = approveService.getApprovePage(query);
        return PageResult.success(result);
    }

    @Operation(summary = "通过审批")
    @PostMapping("/access/{approveId}")
    public Result<?> accessApprove(@PathVariable Long approveId) {
        boolean result = approveService.accessApprove(approveId);
        return Result.judge(result);
    }

    @Operation(summary = "拒绝审批")
    @PostMapping("/refuse/{approveId}")
    public Result<?> refuseApprove(@PathVariable Long approveId) {
        boolean result = approveService.refuseApprove(approveId);
        return Result.judge(result);
    }

    @Operation(summary = "发起")
    @PostMapping("/send")
    public Result<?> sendApprove(@RequestBody @Valid ApproveForm approveForm) {
        boolean result = approveService.sendApprove(approveForm);
        return Result.judge(result);
    }


    @Operation(summary = "学生查询借用设备的审批记录")
    @GetMapping("/getResourceApprove")
    public PageResult<ApprovePageVo> getResourceApprove(ApprovePageQuery query) {
        return PageResult.success(approveService.getResourceApprove(query));
    }


}

