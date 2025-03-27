package work.qimi.robot.system.controller;


import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.system.service.ProjectNodeService;

/**
 * 项目节点表(ProjectNode)表控制层
 *
 * @author 木生火
 * @since 2025-03-23 11:50:58
 */
@Tag(name = "08.项目节点接口")
@RestController
@RequestMapping("/api/v1/projectNode")
public class ProjectNodeController{
    /**
     * 服务对象
     */
    @Autowired
    private ProjectNodeService projectNodeService;

   
}

