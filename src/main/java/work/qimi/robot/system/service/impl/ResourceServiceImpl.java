package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.mapper.ResourceMapper;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.service.ResourceService;

/**
 * (Resource)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:29
 */
@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource> implements ResourceService {

    @Autowired
    private ConverterUtil converterUtil;

    /**
     * 管理员获取资源列表
     *
     * @param resourcePageQuery 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<ResourcePageVo> getAllResourcePage(ResourcePageQuery resourcePageQuery) {

        // 分页
        Page<Resource> page = new Page<>(resourcePageQuery.getPageNum(), resourcePageQuery.getPageSize());

        // 条件
        LambdaQueryWrapper<Resource> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(resourcePageQuery.getName() != null, Resource::getName, resourcePageQuery.getName());

        // 查询
        Page<Resource> resourcePage = this.page(page, wrapper);

        //转换并返回
        return converterUtil.convertPage(resourcePage, ResourcePageVo.class);
    }

    /**
     * 获取资源表单
     *
     * @param resourceId 资源id
     * @return 表单数据
     */
    @Override
    public ResourceFrom getResourceFormData(Long resourceId) {
        Resource resource = this.getById(resourceId);
        return converterUtil.convert(resource, ResourceFrom.class);
    }
}

