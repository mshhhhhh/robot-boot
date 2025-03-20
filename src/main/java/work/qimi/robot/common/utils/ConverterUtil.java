package work.qimi.robot.common.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.core.security.service.PermissionService;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.model.entity.Role;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.vo.UserInfoVO;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author 木生火
 * @since 2025年1月8日
 */
@Component
public class ConverterUtil {

    @Autowired
    private PermissionService permissionService;

    public UserInfoVO toUserInfoVo(User user) {
        UserInfoVO userInfoVO = new UserInfoVO();
        BeanUtil.copyProperties(user, userInfoVO);
        userInfoVO.setUserId(user.getId());

        // 用户角色集合
        Set<String> roles = SecurityUtils.getRoles();
        userInfoVO.setRoles(roles);

        // 用户权限集合
        if (CollectionUtil.isNotEmpty(roles)) {
            Set<String> perms = permissionService.getRolePermsFormCache(roles);
            userInfoVO.setPerms(perms);
        }

        return userInfoVO;
    }


    /**
     * 单个对象转成VO
     *
     * @param source      源对象
     * @param targetClass 目标对象
     * @param <T>
     * @param <X>
     * @return
     */
    public <T, X> X convert(T source, Class<X> targetClass) {
        if (source == null) {
            return null;
        }
        try {
            X target = targetClass.getDeclaredConstructor().newInstance();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            throw new BusinessException("对象转换失败", e);
        }
    }

    /**
     * 列表转换
     */
    public <T, X> List<X> convertList(List<T> sourceList, Class<X> targetClass) {
        if (sourceList == null) {
            return null;
        }
        return sourceList.stream()
                .map(source -> convert(source, targetClass))
                .collect(Collectors.toList());
    }

    /**
     * 分页对象转换
     */
    public <T, X> Page<X> convertPage(Page<T> sourcePage, Class<X> targetClass) {
        Page<X> page = new Page<>();
        BeanUtil.copyProperties(sourcePage, page);
        List<X> xList = convertList(page.getRecords(), targetClass);

        return page.setRecords(xList);
    }

    /**
     * 列表转成选项
     * id对应name
     */
    public <T> List<Option<Long>> toOptions(List<T> sourceList) {
        List<Option<Long>> list = new ArrayList<>(sourceList.size());

        for (T item : sourceList) {
            try {
                Method getIdMethod = item.getClass().getMethod("getId");
                Method getNameMethod = item.getClass().getMethod("getName");

                Long id = (Long) getIdMethod.invoke(item);
                String name = (String) getNameMethod.invoke(item);
                list.add(new Option<>(id, name));
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                // todo这里抛出异常需要改
                throw new RuntimeException(e);
            }

        }
        return list;
    }


}
