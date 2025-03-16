package work.qimi.youlai.system.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.qimi.youlai.system.mapper.DictMapper;
import work.qimi.youlai.system.model.entity.Dict;
import work.qimi.youlai.system.model.vo.DictVO;
import work.qimi.youlai.system.service.DictService;

import java.util.List;

/**
 * 数据字典业务实现类
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Service
@RequiredArgsConstructor
public class DictServiceImpl extends ServiceImpl<DictMapper, Dict> implements DictService {

    /**
     * 获取字典列表（包含字典数据）
     */
    @Override
    public List<DictVO> getAllDictWithData() {
        return this.baseMapper.getAllDictWithData();
    }
}




