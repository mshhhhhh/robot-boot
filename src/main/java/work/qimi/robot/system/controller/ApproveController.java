package work.qimi.robot.system.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.system.service.ApproveService;

/**
 * (Approve)表控制层
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:41
 */
@RestController
@RequestMapping("approve")
public class ApproveController {

    @Autowired
    private ApproveService approveService;




}

