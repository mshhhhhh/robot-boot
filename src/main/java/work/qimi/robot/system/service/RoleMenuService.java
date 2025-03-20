package work.qimi.robot.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.RoleMenu;

import java.util.List;

/**
 * 角色菜单业务接口
 *
 * @author 木生火
 * @since 2.5.0
 */
public interface RoleMenuService extends IService<RoleMenu> {

    /**
     * 刷新权限缓存(所有角色)
     */
    void refreshRolePermsCache();

    /**
     * 获取角色拥有的菜单ID集合
     *
     * @param roleId 角色ID
     * @return 菜单ID集合
     */
    List<Long> listMenuIdsByRoleId(Long roleId);

}
