package work.qimi.youlai.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.system.model.entity.RoleMenu;

import java.util.List;
import java.util.Set;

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
}
