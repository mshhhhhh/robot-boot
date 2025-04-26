package work.qimi.robot.system.controller;

import cn.idev.excel.EasyExcel;
import cn.idev.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.result.ExcelResult;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.common.utils.ExcelUtils;
import work.qimi.robot.system.listener.ResourceImportListener;
import work.qimi.robot.system.model.dto.ResourceExportDto;
import work.qimi.robot.system.model.dto.ResourceImportDTO;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.service.ResourceService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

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

    @Operation(summary = "资源下拉列表")
    @GetMapping("/list")
    public Result<List<Option<Long>>> listTeacherOptions() {
        List<Option<Long>> list = resourceService.listResourceOptions();
        return Result.success(list);
    }


    @Operation(summary = "资源导入模板下载")
    @GetMapping("/template")
    public void downloadTemplate(HttpServletResponse response)  {
        String fileName = "设备导入模板.xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));

        String fileClassPath = "templates" + File.separator + "excel" + File.separator + fileName;
        InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(fileClassPath);

        try (ServletOutputStream outputStream = response.getOutputStream();
             ExcelWriter excelWriter = EasyExcel.write(outputStream).withTemplate(inputStream).build()) {
            excelWriter.finish();
        } catch (IOException e) {
            throw new RuntimeException("设备导入模板下载失败", e);
        }
    }

    @Operation(summary = "导入资源")
    @PostMapping("/import")
    public Result<ExcelResult> importResource(MultipartFile file) throws IOException {
        ResourceImportListener listener = new ResourceImportListener();
        ExcelUtils.importExcel(file.getInputStream(), ResourceImportDTO.class, listener);
        return Result.success(listener.getExcelResult());
    }


    @Operation(summary = "导出资源")
    @GetMapping("/export")
    public void exportResource(ResourcePageQuery query, HttpServletResponse response) throws IOException {
        String fileName = "设备列表.xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));

        List<ResourceExportDto> listedExportResource = resourceService.listExportResource(query);
        EasyExcel.write(response.getOutputStream(), ResourceExportDto.class).sheet("设备列表")
                .doWrite(listedExportResource);
    }


    @Operation(summary = "管理员首页资源使用与剩余数量的饼图")
    @GetMapping("/getPie")
    public Result<Map<String, Integer>> getPie() throws IOException {
        return Result.success(resourceService.getPie());
    }

}