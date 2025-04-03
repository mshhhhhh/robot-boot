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

    @Select("""
                SELECT
                    p.id, p.name, p.teacher_id,p.create_time,p.status,p.num,
                    pn.name AS progress,
                    u.name AS teacher_name
                FROM sys_project p
                LEFT JOIN sys_project_node pn
                    ON pn.project_id = p.id
                    AND pn.current_node = true
                left join sys_user u
                    on u.id = p.teacher_id
                WHERE
                    (#{query.name} IS NULL OR p.name LIKE CONCAT('%', #{query.name}, '%'))
                    AND (#{query.userId} IS NULL OR p.teacher_id = #{teacherId})
            """)
    IPage<ProjectPageVo> getProjectPageList(Page<Project> projectPage, ProjectPageQuery query);
}

