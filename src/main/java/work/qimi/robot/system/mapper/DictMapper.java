package work.qimi.robot.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.Dict;
import work.qimi.robot.system.model.query.DictPageQuery;
import work.qimi.robot.system.model.vo.DictPageVO;
import work.qimi.robot.system.model.vo.DictVO;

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


    /**
     * 字典分页列表
     *
     * @param page 分页参数
     * @param queryParams 查询参数
     * @return 字典分页列表
     */
    Page<DictPageVO> getDictPage(Page<DictPageVO> page, DictPageQuery queryParams);

}




