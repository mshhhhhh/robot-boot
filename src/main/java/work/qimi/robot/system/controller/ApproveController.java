package work.qimi.robot.system.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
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


}

