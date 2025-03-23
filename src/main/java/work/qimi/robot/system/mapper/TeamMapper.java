package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import work.qimi.robot.system.model.entity.Team;
import work.qimi.robot.system.model.query.TeamPageQuery;
import work.qimi.robot.system.model.vo.TeamPageVo;

/**
 * (Team)表数据库访问层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:27
 */
@Mapper
public interface TeamMapper extends BaseMapper<Team> {

    @Select("""
            SELECT
                        t.name,
                        t.user_num,
                        t.project_num,
                        u.name AS teacher_name
                    FROM sys_team t
                    LEFT JOIN sys_user u ON t.user_id = u.id
            WHERE
                    (#{query.name} IS NULL OR t.name LIKE CONCAT('%', #{query.name}, '%'))
                    AND (#{query.userId} IS NULL OR t.user_id = #{query.userId})
            """)
    IPage<TeamPageVo> getAllTeamPage(Page<TeamPageVo> page, TeamPageQuery query);
}

