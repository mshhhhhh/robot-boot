package work.qimi.youlai.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.system.model.entity.Dict;
import work.qimi.youlai.system.model.vo.DictVO;

import java.util.List;

/**
 * 字典业务接口
 *
 * @author 木生火
 * @since 日期
 */
public interface DictService extends IService<Dict> {


    /**
     *  获取字典列表（包含字典数据）
     *
     * @return 字典列表
     */
    List<DictVO> getAllDictWithData();
}
