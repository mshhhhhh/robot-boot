package work.qimi.youlai.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.youlai.system.model.bo.RolePermsBo;
import work.qimi.youlai.system.model.entity.RoleMenu;

import java.util.List;


/**
 * 角色菜单访问层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface RoleMenuMapper extends BaseMapper<RoleMenu> {
    /**
     * 获取权限和拥有权限的角色列表
     */
    List<RolePermsBo> getRolePermsList(String roleCode);
}

