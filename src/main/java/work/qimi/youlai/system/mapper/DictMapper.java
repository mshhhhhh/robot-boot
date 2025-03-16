package work.qimi.youlai.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.entity.Dict;
import work.qimi.youlai.system.model.vo.DictVO;

import java.util.List;

/**
 * 字典 访问层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface DictMapper extends BaseMapper<Dict> {


    /**
     * 获取字典列表（包含字典数据）
     *
     * @return 字典列表
     */
    List<DictVO> getAllDictWithData();

}




