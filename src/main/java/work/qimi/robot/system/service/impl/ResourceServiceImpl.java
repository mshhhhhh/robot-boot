package work.qimi.robot.system.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.mapper.ResourceMapper;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.service.ResourceService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    /**
     * 修改资源
     * @param resourceFrom 资源信息
     * @return 修改结果
     */
    @Override
    public boolean updateResource(ResourceFrom resourceFrom) {
        // form -> entity
        Resource entity = converterUtil.convert(resourceFrom, Resource.class);

        // 修改资源
        return this.updateById(entity);
    }

    /**
     * 删除资源
     *
     * @param idsStr 资源id
     * @return 结果
     */
    @Override
    public boolean deleteResources(String idsStr) {
        // todo 判断是否有人未还
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的数据为空");
        // 逻辑删除
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return this.removeByIds(ids);
    }
}

