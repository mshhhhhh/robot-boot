package work.qimi.youlai.common.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import work.qimi.youlai.core.security.service.PermissionService;
import work.qimi.youlai.core.security.util.SecurityUtils;
import work.qimi.youlai.system.model.entity.User;
import work.qimi.youlai.system.model.vo.UserInfoVO;
import work.qimi.youlai.system.service.UserService;


import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
