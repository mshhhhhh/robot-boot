package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.ProjectNode;

/**
 * 项目节点表(ProjectNode)表数据库访问层
 *
 * @author 木生火
 * @since 2025-03-23 11:50:59
 */
@Mapper
public interface ProjectNodeMapper extends BaseMapper<ProjectNode> {

}

