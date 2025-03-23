package work.qimi.robot.system.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.ProjectNodeMapper;
import work.qimi.robot.system.model.entity.ProjectNode;
import work.qimi.robot.system.service.ProjectNodeService;

/**
 * 项目节点表(ProjectNode)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-23 11:51:00
 */
@Service
public class ProjectNodeServiceImpl extends ServiceImpl<ProjectNodeMapper, ProjectNode> implements ProjectNodeService {

}

