package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.UserResourceMapper;
import work.qimi.robot.system.model.entity.UserResource;
import work.qimi.robot.system.service.UserResourceService;

/**
 * (UserResource)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:26
 */
@Service
public class UserResourceServiceImpl extends ServiceImpl<UserResourceMapper, UserResource> implements UserResourceService {

}

