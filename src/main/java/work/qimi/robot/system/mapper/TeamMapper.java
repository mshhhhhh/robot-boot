package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import work.qimi.robot.system.model.entity.Team;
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
                        t.introduce,
                        te.nickname AS teacher_name
                    FROM sys_team t
                    LEFT JOIN sys_user te ON t.user_id = te.id
            """)
    IPage<TeamPageVo> getAllTeamPage(Page<TeamPageVo> teamPageQuery);
}

