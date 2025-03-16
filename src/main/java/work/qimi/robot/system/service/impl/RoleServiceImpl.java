package work.qimi.robot.system.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.RoleMapper;
import work.qimi.robot.system.service.RoleService;
import work.qimi.robot.system.model.entity.Role;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 角色业务实现类
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Service
@RequiredArgsConstructor
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {


}
