package work.qimi.robot.system.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.system.service.ProjectService;

/**
 * (Project)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@RestController
@RequestMapping("/api/project")
@Tag(name = "Project", description = "xx")
public class ProjectController {

    @Resource
    private ProjectService projectService;

}

