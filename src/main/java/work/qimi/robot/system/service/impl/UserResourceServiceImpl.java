package work.qimi.robot.system.service.impl;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.UserResourceMapper;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.entity.UserResource;
import work.qimi.robot.system.model.form.ResourceBorrowFrom;
import work.qimi.robot.system.model.query.UserResourcePageQuery;
import work.qimi.robot.system.model.vo.UserResourcePageVo;
import work.qimi.robot.system.service.ResourceService;
import work.qimi.robot.system.service.UserResourceService;
import work.qimi.robot.system.service.UserService;

import java.time.LocalDateTime;

/**
 * (UserResource)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:26
 */
@Service
public class UserResourceServiceImpl extends ServiceImpl<UserResourceMapper, UserResource> implements UserResourceService {

    @Autowired
    private ConverterUtil converterUtil;
    @Autowired
    private UserService userService;
    @Autowired
    private ResourceService resourceService;

    /**
     * 借用资源
     *
     * @param resourceBorrowFrom 资源借用表单
     * @return 是否成功
     */
    @Override
    public boolean borrowResource(ResourceBorrowFrom resourceBorrowFrom) {
        // 对象转换
        UserResource entity = converterUtil.convert(resourceBorrowFrom, UserResource.class);

        // 获取当前借用资源
        Resource resource = resourceService.getById(resourceBorrowFrom.getResourceId());
        Assert.notNull(resource, "资源不存在");
        Assert.isTrue(resource.getNumber() > resourceBorrowFrom.getBorrowNum(), "资源数量不足");

        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();
        User user = userService.getById(userId);
        // 当前用户的负责教师
        Long teacherId = user.getTeacherId();


        entity.setUserId(userId);
        entity.setTeacherId(teacherId);
        // 如果是消耗品,无需归还,否则未归还
        entity.setIsReturn(resource.getIsSupplies() ? 2 : 0);

        // 减去资源数量
        resource.setNumber(resource.getNumber() - resourceBorrowFrom.getBorrowNum());
        resourceService.updateById(resource);

        // 入库
        return this.save(entity);
    }

    /**
     * 归还资源
     *
     * @param userResourceId 借用记录id
     * @return 是否成功
     */
    @Override
    public boolean returnResource(Long userResourceId) {
        // 获取当前借用记录
        UserResource userResource = this.getById(userResourceId);

        // 设置实际归还时间
        userResource.setActualReturnTime(LocalDateTime.now());

        // 设置是否归还
        userResource.setIsReturn(1);

        return this.updateById(userResource);
    }

    /**
     * 获取借用记录分页列表
     *
     * @param userResourcePageQuery 借用记录分页查询参数
     * @return 借用记录分页列表
     */
    @Override
    public IPage<UserResourcePageVo> getAllUserResourcePage(UserResourcePageQuery userResourcePageQuery) {
        Page<UserResource> page = new Page<>(userResourcePageQuery.getPageNum(), userResourcePageQuery.getPageSize());

        LambdaQueryWrapper<UserResource> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(userResourcePageQuery.getResourceId() != null, UserResource::getResourceId, userResourcePageQuery.getResourceId());


        return null;
    }
}

