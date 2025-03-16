package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.Project;

/**
 * (Project)表数据库访问层
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Mapper
public interface ProjectMapper extends BaseMapper<Project> {

}

