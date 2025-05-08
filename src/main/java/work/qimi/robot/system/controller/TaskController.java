package work.qimi.robot.system.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.GiveTaskForm;
import work.qimi.robot.system.model.query.CaptainTaskPageQuery;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.CaptainTaskPageVo;
import work.qimi.robot.system.model.vo.MyTaskPageVo;
import work.qimi.robot.system.service.TaskService;

import java.io.IOException;
import java.util.Map;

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

    @Operation(summary = "点击开始/完成任务的按钮(0开始/1完成)")
    @PostMapping("/start/{taskId}/{flag}")
    public Result<?> startTask(@PathVariable String taskId, @PathVariable Integer flag) {
        return Result.judge(taskService.startTask(taskId, flag));
    }


    @Operation(summary = "获取队长已分配任务分页信息")
    @GetMapping("/page/captain")
    public PageResult<CaptainTaskPageVo> getCaptainTaskPageInfo(CaptainTaskPageQuery query) {
        IPage<CaptainTaskPageVo> result = taskService.getCaptainTaskPageInfo(query);
        return PageResult.success(result);
    }


    @Operation(summary = "队长分配任务")
    @PostMapping("/give")
    public Result<?> giveTask(@RequestBody @Valid GiveTaskForm form) {
        return Result.judge(taskService.giveTask(form));
    }

    @Operation(summary = "队长修改分配任务")
    @PostMapping("/update")
    public Result<?> updateTask(@RequestBody @Valid GiveTaskForm form) {
        return Result.judge(taskService.updateTask(form));
    }


    @Operation(summary = "队长删除分配任务")
    @PostMapping("/delete/{taskId}")
    public Result<?> deleteTask(@PathVariable String taskId) {
        return Result.judge(taskService.deleteTask(taskId));
    }

    @Operation(summary = "学生首页获取我的任务数量")
    @GetMapping("/getMyTaskNum")
    public Result<Integer> getMyTaskNum() {
        return Result.success(taskService.getMyTaskNum());
    }

    @Operation(summary = "学生首页已完成的任务数与未开始的任务,进行中任务数量饼图")
    @GetMapping("/getPie")
    public Result<Map<String, Integer>> getPie() throws IOException {
        return Result.success(taskService.getPie());
    }


}

