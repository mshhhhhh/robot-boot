package work.qimi.robot.system.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.system.service.TaskService;

import java.io.Serializable;
import java.util.List;

/**
 * (Task)表控制层
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:42
 */
@RestController
@RequestMapping("task")
public class TaskController {
    /**
     * 服务对象
     */
    @Resource
    private TaskService taskService;

}

