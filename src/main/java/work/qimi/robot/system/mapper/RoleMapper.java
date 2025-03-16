package work.qimi.robot.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.Role;

/**
 * 角色访问层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {


}
