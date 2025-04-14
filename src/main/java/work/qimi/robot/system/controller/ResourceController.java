package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.service.ResourceService;

import java.util.List;

/**
 * (Resource)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:29
 */
@Tag(name = "09.设备接口")
@RestController
@RequestMapping("/api/v1/resource")
public class ResourceController {

    @Resource
    private ResourceService resourceService;


    @Operation(summary = "获取资源列表")
    @GetMapping("/page")
    public PageResult<ResourcePageVo> getAllResourcePage(ResourcePageQuery resourcePageQuery) {
        IPage<ResourcePageVo> result = resourceService.getAllResourcePage(resourcePageQuery);
        return PageResult.success(result);
    }

    @Operation(summary = "资源表单数据")
    @GetMapping("/{resourceId}/form")
    public Result<ResourceFrom> getResourceForm(
            @Parameter(description = "资源id") @PathVariable Long resourceId
    ) {
        ResourceFrom resourceFrom = resourceService.getResourceFormData(resourceId);
        return Result.success(resourceFrom);
    }

    @Operation(summary = "修改资源信息")
    @PutMapping(value = "/{id}")
    public Result<?> updateResource(@Parameter(description = "资源id") @PathVariable Long id, @RequestBody @Valid ResourceFrom resourceFrom) {
        resourceFrom.setId(id);
        boolean result = resourceService.updateResource(resourceFrom);
        return Result.judge(result);
    }

    @Operation(summary = "删除资源")
    @DeleteMapping("/{ids}")
//    @PreAuthorize("@ss.hasPerm('sys:user:delete')")
//    @Log(value = "删除用户", module = LogModuleEnum.USER)
    public Result<Void> deleteResources(
            @Parameter(description = "资源ID，多个以英文逗号(,)分割") @PathVariable String ids
    ) {
        boolean result = resourceService.deleteResources(ids);
        return Result.judge(result);
    }

    @Operation(summary = "新增资源")
    @PostMapping
    public Result<?> saveResource(@RequestBody @Valid ResourceFrom resourceFrom) {
        boolean result = resourceService.saveResource(resourceFrom);
        return Result.judge(result);
    }


    // todo 导入


    @Operation(summary = "资源下拉列表")
    @GetMapping("/list")
    public Result<List<Option<Long>>> listTeacherOptions() {
        List<Option<Long>> list = resourceService.listResourceOptions();
        return Result.success(list);
    }
}

