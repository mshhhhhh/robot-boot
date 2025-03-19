package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectPageVo;

/**
 * (Project)表数据库访问层
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Mapper
public interface ProjectMapper extends BaseMapper<Project> {

//    @Select()
//    IPage<ProjectPageVo> getProjectPageList(Page<Project> projectPage, ProjectPageQuery query);
}

