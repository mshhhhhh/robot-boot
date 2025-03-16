package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.ProjectMapper;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.service.ProjectService;

/**
 * (Project)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectMapper, Project> implements ProjectService {

}

