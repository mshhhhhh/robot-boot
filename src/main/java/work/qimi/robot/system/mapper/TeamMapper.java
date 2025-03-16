package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import work.qimi.robot.system.model.entity.Team;

/**
 * (Team)表数据库访问层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:27
 */
@Mapper
public interface TeamMapper extends BaseMapper<Team> {

}

