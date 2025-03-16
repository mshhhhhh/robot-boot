package work.qimi.youlai.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.entity.DictData;

/**
 * 字典数据映射层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface DictDataMapper extends BaseMapper<DictData> {

    /**
     * 字典数据分页列表
     */
//    Page<DictDataPageVO> getDictDataPage(Page<DictDataPageVO> page, DictDataPageQuery queryParams);

}




