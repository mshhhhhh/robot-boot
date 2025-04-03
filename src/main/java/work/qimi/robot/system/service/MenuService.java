package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.system.model.entity.Menu;
import work.qimi.robot.system.model.form.MenuForm;
import work.qimi.robot.system.model.query.MenuQuery;
import work.qimi.robot.system.model.vo.MenuVo;
import work.qimi.robot.system.model.vo.RouteVo;


import java.util.List;

/**
 * 菜单业务接口
 * 
 * @author 木生火
 * @since 2025年1月6日
 */
public interface MenuService extends IService<Menu> {

    /**
     * 获取路由列表
     */
    List<RouteVo> getCurrentUserRoutes();

    List<MenuVo> listMenus(MenuQuery queryParams);

    List<Option<Long>> listMenuOptions(boolean onlyParent);

    boolean saveMenu(MenuForm menuForm);

    MenuForm getMenuForm(Long id);

    boolean deleteMenu(Long id);

    boolean updateMenuVisible(Long menuId, Integer visible);
}
