package work.qimi.youlai.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.youlai.system.model.entity.Menu;
import work.qimi.youlai.system.model.vo.RouteVO;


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
    List<RouteVO> getCurrentUserRoutes();

}
