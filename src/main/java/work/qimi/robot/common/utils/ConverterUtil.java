package work.qimi.robot.common.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.core.security.service.PermissionService;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.vo.UserInfoVO;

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
    public static <T, X> X convert(T source, Class<X> targetClass) {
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
    public static <T, X> List<X> convertList(List<T> sourceList, Class<X> targetClass) {
        if (sourceList == null) {
            return null;
        }
        return sourceList.stream()
                .map(source -> convert(source, targetClass))
                .collect(Collectors.toList());
    }

    public static <T, X> Page<X> convertPage(Page<T> sourcePage, Class<X> targetClass) {
        Page<X> page = new Page<>();
        BeanUtil.copyProperties(sourcePage, page);
        List<X> xList = convertList(page.getRecords(), targetClass);

        return page.setRecords(xList);
    }


//    public List<TaskFrontVo> taskListToVo(List<TTask> taskList) {
//        //用户id对应名
//        List<String> userIds = taskList.stream().map(TTask::getUserId).toList();
//        Map<String, String> userMap = tUserService
//                .listByIds(userIds)
//                .stream()
//                .collect(Collectors.toMap(TUser::getId, TUser::getName));
//
//        //地点id对应地点
//        List<String> placeIds = taskList.stream()
//                .flatMap(task -> Stream.of(task.getPlaceStart(), task.getPlaceEnd()))
//                .distinct()
//                .toList();
//        List<TPlace> tPlaces = tPlaceService.listByIds(placeIds);
//        List<PlaceVo> placeVos = this.placeListToVo(tPlaces);
//        Map<String, PlaceVo> placeMap = placeVos.stream().collect(Collectors.toMap(PlaceVo::getId, item -> item));
//
//        return taskList.stream().map(item -> {
//            TaskFrontVo taskFrontVo = new TaskFrontVo();
//            BeanUtil.copyProperties(item, taskFrontVo);
//            taskFrontVo.setUsername(userMap.get(item.getUserId()));
//            taskFrontVo.setTPlaceStart(placeMap.get(item.getPlaceStart()));
//            taskFrontVo.setTPlaceEnd(placeMap.get(item.getPlaceEnd()));
//            return taskFrontVo;
//        }).toList();
//    }

}
