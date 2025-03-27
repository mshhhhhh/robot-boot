package work.qimi.robot.system.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.system.service.UserResourceService;

/**
 * (UserResource)表控制层
 *
 * @author 木生火
 * @since 2025-03-16 19:45:26
 */
@Tag(name = "10.借用记录接口")
@RestController
@RequestMapping("/api/v1/userResource")
public class UserResourceController   {

    @Resource
    private UserResourceService userResourceService;

}

