package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.form.StartProjectForm;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.*;
import work.qimi.robot.system.service.ProjectService;

import java.util.List;
import java.util.Map;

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

    @Operation(summary = "学生的我的项目列表")
    @GetMapping("/getMyProject")
    public PageResult<ProjectPageVo> getMyProject(ProjectPageQuery query) {
        IPage<ProjectPageVo> page = projectService.getMyProject(query);
        return PageResult.success(page);
    }


    @Operation(summary = "项目表单数据")
    @GetMapping("/{projectId}/form")
    public Result<ProjectForm> getUserForm(
            @Parameter(description = "项目id") @PathVariable Long projectId
    ) {
        ProjectForm formData = projectService.getProjectFormData(projectId);
        return Result.success(formData);
    }

    @Operation(summary = "成员信息")
    @GetMapping("/{projectId}/userList")
    public Result<List<UserProjectListVo>> getUserList(
            @Parameter(description = "项目id") @PathVariable Long projectId
    ) {
        List<UserProjectListVo> userListData = projectService.getUserListData(projectId);
        return Result.success(userListData);
    }


    @Operation(summary = "修改项目基本信息")
    @PutMapping(value = "/{id}")
    public Result<Void> updateProject(@RequestBody @Valid ProjectForm projectForm, @PathVariable Long id) {
        projectForm.setId(id);
        return Result.judge(projectService.updateProject(projectForm));
    }

    @Operation(summary = "删除项目")
    @DeleteMapping("/{ids}")
    public Result<Void> deleteProjects(
            @Parameter(description = "项目ID，多个以英文逗号(,)分割") @PathVariable String ids
    ) {
        boolean result = projectService.deleteProjects(ids);
        return Result.judge(result);
    }

    @Operation(summary = "获取教师总数,项目总数,项目成员总数,归档项目占总项目比例")
    @GetMapping("/getTotal")
    public Result<Map<String, Integer>> getTotal() {
        Map<String, Integer> result = projectService.getTotal();
        return Result.success(result);
    }

    @Operation(summary = "新增项目")
    @PostMapping
    public Result<?> saveProject(@RequestBody @Valid ProjectForm projectForm) {
        return Result.judge(projectService.saveProject(projectForm));
    }


    @Operation(summary = "归档项目")
    @PostMapping("/archive/{projectId}")
    public Result<?> archiveProject(@PathVariable String projectId) {
        return Result.judge(projectService.archiveProject(projectId));
    }

    @Operation(summary = "启动项目")
    @PostMapping("/start/{projectId}")
    public Result<?> startProject(@PathVariable Long projectId, @RequestBody @Valid StartProjectForm startProjectForm) {
        return Result.judge(projectService.startProject(projectId, startProjectForm));
    }


    @Operation(summary = "设置队长")
    @PostMapping("/setCaptain/{projectId}/{userId}")
    public Result<?> setCaptain(@PathVariable Long projectId, @PathVariable Long userId) {
        return Result.judge(projectService.setCaptain(projectId, userId));
    }

    @Operation(summary = "获取项目下拉列表")
    @GetMapping("/project")
    public Result<List<Option<Long>>> listProjectOptions() {
        List<Option<Long>> list = projectService.listProjectOptions();
        return Result.success(list);
    }

    @Operation(summary = "管理员首页每日增加的项目数量折线图/柱状图")
    @GetMapping("/getEcharts")
    public Result<List<Map<String, Object>>> get(@RequestParam(defaultValue = "7") int days) {
        return Result.success(projectService.getEcharts(days));
    }

    @Operation(summary = "教师首页获取我的项目数量")
    @GetMapping("/getTeacherProject")
    public Result<Integer> getTeacherProject() {
        return Result.success(projectService.getTeacherProject());
    }


    @Operation(summary = "学生首页获取我参与过的项目数量")
    @GetMapping("/getStudentProject")
    public Result<Integer> getStudentProject() {
        return Result.success(projectService.getStudentProject());
    }

    @Operation(summary = "教师查看某个项目下的某个成员的具体任务")
    @GetMapping("/getTaskDetail/{projectId}/{studentId}")
    public Result<List<TaskVo>> getTaskDetail(@Parameter(description = "项目id") @PathVariable Long projectId, @PathVariable String studentId) {
        return Result.success(projectService.getTaskDetail(projectId, studentId));
    }


    @Operation(summary = "学生获取我的项目下拉列表")
    @GetMapping("/getMyProjectList")
    public Result<List<Option<Long>>> getMyProjectList() {
        List<Option<Long>> list = projectService.getMyProjectList();
        return Result.success(list);
    }

    @Operation(summary = "队长获取我担任队长的项目列表")
    @GetMapping("/getMyCaptainProjectList")
    public Result<List<ProjectVo>> getMyCaptainProjectList(@RequestParam Integer flag) {
        // flag 0是获取历史所有项目,1是获取当前进行中的项目
        List<ProjectVo> list = projectService.getMyCaptainProjectList(flag);
        return Result.success(list);
    }

    @Operation(summary = "获取项目节点下拉列表")
    @GetMapping("/getProjectNodeList/{projectId}")
    public Result<List<ProjectNodeVo>> getProjectNodeList(@PathVariable Long projectId) {
        List<ProjectNodeVo> list = projectService.getProjectNodeList(projectId);
        return Result.success(list);
    }

    @Operation(summary = "获取项目下成员下拉列表")
    @GetMapping("/getProjectMemberList/{projectId}")
    public Result<List<StudentVo>> getProjectMemberList(@PathVariable Long projectId) {
        List<StudentVo> list = projectService.getProjectMemberList(projectId);
        return Result.success(list);
    }


    @Operation(summary = "学生主动退出项目")
    @PostMapping("/quit-project/{projectId}")
    public Result<?> quitProject(@PathVariable Long projectId) {
        return Result.judge(projectService.quitProject(projectId));
    }

    @Operation(summary = "教师移除项目成员")
    @PostMapping("/remove-project/{projectId}/{userId}")
    public Result<?> removeProject(@PathVariable Long projectId, @PathVariable Long userId) {
        return Result.judge(projectService.removeProject(projectId,userId));
    }



}

