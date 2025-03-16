package work.qimi.youlai.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.common.model.Option;
import work.qimi.youlai.system.model.entity.DictData;

import java.util.List;

/**
 * 字典数据接口
 *
 * @author 木生火
 * @since 2025/1/6
 */
public interface DictDataService extends IService<DictData> {


    /**
     * 获取字典数据列表
     *
     * @param dictCode 字典编码
     * @return
     */
    List<Option<String>> getDictDataList(String dictCode);
}
