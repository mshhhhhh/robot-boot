package work.qimi.youlai.system.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.youlai.common.result.Result;
import work.qimi.youlai.system.model.vo.DictVO;
import work.qimi.youlai.system.service.DictService;

import java.util.List;

/**
 * 字典控制层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Tag(name = "06.字典接口")
@RestController
@RequestMapping("/api/v1/dict")
public class DictController {

    @Autowired
    private DictService dictService;

    @Operation(summary = "所有字典列表")
    @GetMapping("/list")
    public Result<List<DictVO>> getAllDictWithData() {
//        List<DictVO> list = dictService.getAllDictWithData();
        List<DictVO> list = List.of();
        return Result.success(list);
    }


}
