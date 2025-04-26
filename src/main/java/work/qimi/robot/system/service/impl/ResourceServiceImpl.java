package work.qimi.robot.system.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.mapper.ResourceMapper;
import work.qimi.robot.system.model.dto.ResourceExportDto;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.model.entity.UserResource;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;
import work.qimi.robot.system.service.ResourceService;
import work.qimi.robot.system.service.UserResourceService;

import java.util.*;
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
    @Autowired
    @Lazy
    private UserResourceService userResourceService;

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
        wrapper.like(resourcePageQuery.getIsSupplies() != null, Resource::getIsSupplies, resourcePageQuery.getIsSupplies());
        if (resourcePageQuery.getTimes() != null && !resourcePageQuery.getTimes().isEmpty()) {
            wrapper.ge(resourcePageQuery.getTimes().get(0) != null, Resource::getCreateTime, resourcePageQuery.getTimes().get(0));
        }
        if (resourcePageQuery.getTimes() != null && !resourcePageQuery.getTimes().isEmpty()) {
            wrapper.le(resourcePageQuery.getTimes().get(1) != null, Resource::getCreateTime, resourcePageQuery.getTimes().get(1));
        }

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
     *
     * @param resourceFrom 资源信息
     * @return 修改结果
     */
    @Override
    public boolean updateResource(ResourceFrom resourceFrom) {
        // form -> entity
        Resource entity = converterUtil.convert(resourceFrom, Resource.class);

        // 获取原本的资源
        Resource resource = this.getById(resourceFrom.getId());

        // 如果数量不一致,需要修改剩余数量
        if (!Objects.equals(resource.getNumber(), resourceFrom.getNumber())) {
            int i = resource.getNumber() - resourceFrom.getNumber();
            if (i > 0) {
                // 数量减少,需要判断减少数量是否大于剩余数量
                if (resource.getRemainNum() - i < 0) {
                    // 报错
                    throw new BusinessException("减少数量不能小于剩余数量!");
                }
                entity.setRemainNum(resource.getRemainNum() - i);

            } else {
                // 数量增加
                entity.setRemainNum(resource.getRemainNum() - i);
            }
        }

        // 如果想改是否是消耗品
        if (!Objects.equals(resource.getIsSupplies(), resourceFrom.getIsSupplies())) {
            // 判断剩余数量和总量是否相等,相等才能修改
            if (!Objects.equals(resource.getRemainNum(), resource.getNumber())) {
                throw new BusinessException("资源已被借出,是否是消耗品不能修改!");
            }
        }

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
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的数据为空");

        // 资源id
        List<Long> ids = Arrays.stream(idsStr.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());

        // 判断是否有人未还
        LambdaQueryWrapper<UserResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(UserResource::getResourceId, ids);
        List<UserResource> list = userResourceService.list(wrapper);

        // 如果不为消耗品,并且未归还则不能删除
        if (list.isEmpty()) {
            return this.removeByIds(ids);
        }

        for (UserResource userResource : list) {
            if (userResource.getIsReturn() == 0) {
                throw new BusinessException("资源未归还!");
            }
        }

        // 逻辑删除
        return this.removeByIds(ids);
    }

    /**
     * 添加资源
     *
     * @param resourceFrom 资源信息
     * @return 是否成功
     */
    @Override
    public boolean saveResource(ResourceFrom resourceFrom) {
        // 保存资源
        Resource entity = converterUtil.convert(resourceFrom, Resource.class);

        // 校验 name 是否唯一
        String name = entity.getName();

        // 设置剩余数量
        entity.setRemainNum(entity.getNumber());

        long count = this.count(new LambdaQueryWrapper<Resource>()
                .eq(Resource::getName, name)
        );

        Assert.isTrue(count == 0, "设备名称已存在!");

        return this.save(entity);
    }


    /**
     * 获取资源下拉列表
     *
     * @return 下拉选项
     */
    @Override
    public List<Option<Long>> listResourceOptions() {
        List<Resource> resourceList = this.list();
        if (resourceList.isEmpty()) {
            return List.of();
        }
        return resourceList.stream().map(item -> new Option<>(item.getId(), item.getName())).toList();
    }

    /**
     * 导出
     *
     * @param query 查询参数
     * @return 导出列表
     */
    @Override
    public List<ResourceExportDto> listExportResource(ResourcePageQuery query) {

        return List.of();
    }

    /**
     * 获取管理员首页资源使用与剩余数量的饼图
     *
     * @return key-value
     */
    @Override
    public Map<String, Integer> getPie() {
        List<Resource> resourceList = this.list();


        int used = 0;
        int remain = 0;

        if (resourceList == null || resourceList.isEmpty()) {
            Map<String, Integer> result = new HashMap<>();
            result.put("used", used);
            result.put("remain", remain);
            return result;
        }

        for (Resource resource : resourceList) {
            remain += resource.getRemainNum();
            used += resource.getNumber() - resource.getRemainNum();
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("used", used);
        result.put("remain", remain);
        return result;
    }


}

