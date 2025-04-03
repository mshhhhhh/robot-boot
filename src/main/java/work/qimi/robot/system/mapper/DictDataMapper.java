package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.DictData;
import work.qimi.robot.system.model.query.DictDataPageQuery;
import work.qimi.robot.system.model.vo.DictDataPageVo;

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
    Page<DictDataPageVo> getDictDataPage(Page<DictDataPageVo> page, DictDataPageQuery queryParams);

}




