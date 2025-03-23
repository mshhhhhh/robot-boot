package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.query.TeamPageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.model.vo.TeamPageVo;
import work.qimi.robot.system.service.ResourceService;

/**
 * (Resource)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:29
 */
@RestController
@RequestMapping("/api/v1/resource")
@Tag(name = "Resource", description = "xx")
public class ResourceController   {

    @Resource
    private ResourceService resourceService;


    @Operation(summary = "管理员获取资源列表")
    @GetMapping("/page")
    public PageResult<ResourcePageVo> getAllResourcePage(ResourcePageQuery resourcePageQuery) {
        IPage<ResourcePageVo> result = resourceService.getAllResourcePage(resourcePageQuery);
        return PageResult.success(result);

    }

}

