package work.qimi.robot.system.controller;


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
@RestController
@RequestMapping("projectNode")
public class ProjectNodeController{
    /**
     * 服务对象
     */
    @Autowired
    private ProjectNodeService projectNodeService;

   
}

