package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Team;
import work.qimi.robot.system.model.query.TeamPageQuery;
import work.qimi.robot.system.model.vo.TeamPageVo;

/**
 * @author 木生火
 * @since 2025-03-16 19:55:06
 */
public interface TeamService extends IService<Team> {

    IPage<TeamPageVo> getAllTeamPage(TeamPageQuery teamPageQuery);
}
