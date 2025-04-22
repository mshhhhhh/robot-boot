package work.qimi.robot.system.listener;

import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.json.JSONUtil;
import cn.idev.excel.context.AnalysisContext;
import cn.idev.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import work.qimi.robot.common.result.ExcelResult;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.model.dto.ResourceImportDTO;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.service.ResourceService;

/**
 * 导入监听器
 *
 * @author 木生火
 * @since 2025年4月22日
 */
@Slf4j
public class ResourceImportListener extends AnalysisEventListener<ResourceImportDTO> {

    /**
     * Excel 导入结果
     */
    @Getter
    private final ExcelResult excelResult;
    private final ResourceService resourceService;
    private final ConverterUtil converterUtil;

    /**
     * 当前行
     */
    private Integer currentRow = 1;


    public ResourceImportListener() {
        this.excelResult = SpringUtil.getBean(ExcelResult.class);
        this.resourceService = SpringUtil.getBean(ResourceService.class);
        this.converterUtil = SpringUtil.getBean(ConverterUtil.class);
    }

    @Override
    public void invoke(ResourceImportDTO resourceImportDTO, AnalysisContext analysisContext) {
        log.info("解析到一条用户数据:{}", JSONUtil.toJsonStr(resourceImportDTO));

        boolean validation = true;
        String errorMsg = "第" + currentRow + "行数据校验失败：";

        String name = resourceImportDTO.getName();
        if (StrUtil.isBlank(name)) {
            errorMsg += "设备名为空；";
            validation = false;
        } else {
            long count = resourceService.count(new LambdaQueryWrapper<Resource>().eq(Resource::getName, name));
            if (count > 0) {
                errorMsg += "设备已存在；";
                validation = false;
            }
        }

        Integer number = resourceImportDTO.getNumber();
        if (number == null) {
            errorMsg += "设备数量为空；";
            validation = false;
        }

        String isSupplies = resourceImportDTO.getIsSupplies();
        if (StrUtil.isBlank(isSupplies)) {
            errorMsg += "设备是否为消耗品为空；";
            validation = false;
        }

        String location = resourceImportDTO.getLocation();
        if (StrUtil.isBlank(location)) {
            errorMsg += "存放位置为空；";
            validation = false;
        }

        if (validation) {
            // 如果通过校验,持久化到数据库
            Resource convert = converterUtil.convert(resourceImportDTO, Resource.class);
            convert.setRemainNum(number);
            // 是否是消耗品转成0/1
            convert.setIsSupplies("是".equals(isSupplies));

            resourceService.save(convert);
        } else {
            excelResult.setInvalidCount(excelResult.getInvalidCount() + 1);
            excelResult.getMessageList().add(errorMsg);
        }

        currentRow++;
    }


    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        log.info("所有数据解析完成！");

    }
}
