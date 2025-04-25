package work.qimi.robot.system.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.MyTaskPageVo;
import work.qimi.robot.system.service.TaskService;

/**
 * (Task)表控制层
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:42
 */
@RestController
@RequestMapping("task")
public class TaskController {
    /**
     * 服务对象
     */
    @Resource
    private TaskService taskService;

    @Operation(summary = "获取我的任务分页信息")
    @GetMapping("/page")
    public PageResult<MyTaskPageVo> getMyTaskPageInfo(MyTaskPageQuery query) {
        IPage<MyTaskPageVo> result = taskService.getMyTaskPageInfo(query);
        return PageResult.success(result);
    }

    @Operation(summary = "点击开始任务的按钮")
    @PostMapping("/start/{taskId}")
    public Result<?> startTask(@PathVariable String taskId) {
        return Result.judge(taskService.startTask(taskId));
    }


}

