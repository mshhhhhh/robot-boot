package work.qimi.robot.system.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.system.service.ResourceService;

/**
 * (Resource)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:29
 */
@RestController
@RequestMapping("/api/resource")
@Tag(name = "Resource", description = "xx")
public class ResourceController   {

    @Resource
    private ResourceService resourceService;



}

