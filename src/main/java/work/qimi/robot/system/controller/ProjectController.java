package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectPageVo;
import work.qimi.robot.system.service.ProjectService;

/**
 * (Project)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@RestController
@RequestMapping("/api/v1/project")
@Tag(name = "Project", description = "xx")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Operation(summary = "项目列表")
    @GetMapping("/list")
    // 如果这里跳过了认证，则不能鉴权
    public PageResult<ProjectPageVo> getProjectPageList(ProjectPageQuery query) {
        IPage<ProjectPageVo> page = projectService.getProjectPageList(query);
        return PageResult.success(page);
    }

}

