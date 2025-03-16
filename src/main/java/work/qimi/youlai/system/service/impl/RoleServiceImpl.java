package work.qimi.youlai.system.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.qimi.youlai.system.mapper.RoleMapper;
import work.qimi.youlai.system.service.RoleService;
import work.qimi.youlai.system.model.entity.Role;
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
