package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectPageVo;
import work.qimi.robot.system.service.ProjectService;

/**
 * (Project)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Tag(name = "07.项目信息接口")
@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Operation(summary = "项目列表")
    @GetMapping("/list")
    public PageResult<ProjectPageVo> getProjectPageList(ProjectPageQuery query) {
        IPage<ProjectPageVo> page = projectService.getProjectPageList(query);
        return PageResult.success(page);
    }

    @Operation(summary = "项目表单数据")
    @GetMapping("/{projectId}/form")
//    @Log(value = "用户表单数据", module = LogModuleEnum.USER)
    public Result<ProjectForm> getUserForm(
            @Parameter(description = "用户ID") @PathVariable Long projectId
    ) {
        ProjectForm formData = projectService.getProjectFormData(projectId);
        return Result.success(formData);
    }

}

