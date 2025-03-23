package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.TeamMapper;
import work.qimi.robot.system.model.entity.Team;
import work.qimi.robot.system.model.query.TeamPageQuery;
import work.qimi.robot.system.model.vo.TeamPageVo;
import work.qimi.robot.system.service.TeamService;

/**
 * (Resource)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:29
 */
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team> implements TeamService {

    @Override
    public IPage<TeamPageVo> getAllTeamPage(TeamPageQuery teamPageQuery) {

        return this.getBaseMapper().getAllTeamPage(new Page<>(teamPageQuery.getPageNum(), teamPageQuery.getPageSize()),teamPageQuery);
    }
}

