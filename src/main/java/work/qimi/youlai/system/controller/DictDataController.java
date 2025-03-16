package work.qimi.youlai.system.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.youlai.common.model.Option;
import work.qimi.youlai.common.result.Result;
import work.qimi.youlai.system.service.DictDataService;

import java.util.List;

/**
 * 字典数据控制层
 *
 * @author 木生火
 * @since 2.9.0
 */
@Tag(name = "07.字典数据接口")
@RestController
@RequestMapping("/api/v1/dict-data")
public class DictDataController {

    @Autowired
    private DictDataService dictDataService;

    @Operation(summary = "字典数据列表")
    @GetMapping("/{dictCode}/options")
    public Result<List<Option<String>>> getDictDataList(
            @Parameter(description = "字典编码") @PathVariable String dictCode
    ) {
        List<Option<String>> options = dictDataService.getDictDataList(dictCode);
        return Result.success(options);
    }

}
