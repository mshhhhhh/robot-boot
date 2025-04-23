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
import work.qimi.robot.system.model.entity.*;
import work.qimi.robot.system.model.form.ResourceBorrowFrom;
import work.qimi.robot.system.model.query.UserResourcePageQuery;
import work.qimi.robot.system.model.vo.UserResourcePageVo;
import work.qimi.robot.system.service.*;

import java.time.LocalDateTime;
import java.util.List;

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
    @Autowired
    private UserRoleService userRoleService;
    @Autowired
    private RoleService roleService;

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

        // 将资源数量加回去
        Resource resource = resourceService.getById(userResource.getResourceId());
        resource.setNumber(resource.getNumber() + userResource.getBorrowNum());
        resourceService.updateById(resource);

        return this.updateById(userResource);
    }

    /**
     * todo获取借用记录分页列表
     *
     * @param userResourcePageQuery 借用记录分页查询参数
     * @return 借用记录分页列表
     */
    @Override
    public IPage<UserResourcePageVo> getAllUserResourcePage(UserResourcePageQuery userResourcePageQuery) {
        Page<UserResource> page = new Page<>(userResourcePageQuery.getPageNum(), userResourcePageQuery.getPageSize());

        LambdaQueryWrapper<UserResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userResourcePageQuery.getResourceId() != null, UserResource::getResourceId, userResourcePageQuery.getResourceId());
        wrapper.eq(userResourcePageQuery.getStatus() != null, UserResource::getIsReturn, userResourcePageQuery.getStatus());
        if (userResourcePageQuery.getTimes() != null && !userResourcePageQuery.getTimes().isEmpty()) {
            wrapper.ge(userResourcePageQuery.getTimes().get(0) != null, UserResource::getCreateTime, userResourcePageQuery.getTimes().get(0));
        }
        if (userResourcePageQuery.getTimes() != null && !userResourcePageQuery.getTimes().isEmpty()) {
            wrapper.le(userResourcePageQuery.getTimes().get(1) != null, UserResource::getCreateTime, userResourcePageQuery.getTimes().get(1));
        }

        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();

        List<UserRole> userRoleList = userRoleService.list(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, userId));
        List<Long> roleList = userRoleList.stream().map(UserRole::getRoleId).toList();
        List<Role> roles = roleService.listByIds(roleList);
        List<String> roleName = roles.stream().map(Role::getName).toList();


        if (roleName.contains("教师")) {
            // 教师可以看到自己学生的
            wrapper.eq(UserResource::getTeacherId, userId);

        } else if (roleName.contains("学生")) {
            // 学生只能看自己的借用记录
            wrapper.eq(UserResource::getUserId, userId);
        }

        Page<UserResource> userResourcePage = this.page(page, wrapper);

        return converterUtil.convertPage(userResourcePage, UserResourcePageVo.class);

        /**
         * 返回值
         *                 "avatar": null,
         *                 "name": null,
         *                 "mobile": null,
         *                 "teacherName": null,
         *                 "username": null,
         *                 "resourceName": null,
         *                 "borrowNum": 1,
         *                 "borrowReason": "借来玩玩",
         *                 "expectedReturnTime": "2025-04-14 23:22:54",
         *                 "actualReturnTime": "2025-04-14 23:23:01",
         *                 "isReturn": 0,
         *                 "isSupplies": null,
         *                 "createTime": "2025-04-14 23:23:24"
         */
    }

    /**
     * 发消息催还
     *
     * @param userResourceId 借用记录id
     * @return 是否成功
     */
    @Override
    public boolean urgeReturn(Long userResourceId) {
        UserResource userResource = this.getById(userResourceId);

        return false;
    }


}

