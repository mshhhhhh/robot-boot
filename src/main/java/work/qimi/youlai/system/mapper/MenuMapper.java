package work.qimi.youlai.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.entity.Menu;

import java.util.List;
import java.util.Set;

/**
 * 菜单访问层
 *
 * @author 木生火
 * @since 2025年1月6日
 */

@Mapper
public interface MenuMapper extends BaseMapper<Menu> {

    /**
     * 获取菜单路由列表
     *
     * @param roleCodes 角色编码集合
     */
    List<Menu> getMenusByRoleCodes(Set<String> roleCodes);

}
