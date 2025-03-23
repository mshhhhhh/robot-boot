package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.exception.BusinessException;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.system.model.query.TeamPageQuery;
import work.qimi.robot.system.model.vo.TeamPageVo;
import work.qimi.robot.system.service.TeamService;

/**
 * (Team)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:28
 */
@RestController
@RequestMapping("/api/v1/team")
@Tag(name = "Team", description = "xx")
public class TeamController {

    @Resource
    private TeamService teamService;


    @Operation(summary = "所有团队列表")
    @GetMapping("/page")
    public PageResult<TeamPageVo> getAllTeamPage(TeamPageQuery teamPageQuery) {
        IPage<TeamPageVo> result = teamService.getAllTeamPage(teamPageQuery);
        return PageResult.success(result);

    }

    @Operation(summary = "所有团队列表")
    @GetMapping("/test")
    public String test() {

        throw new BusinessException("test");


    }

}

