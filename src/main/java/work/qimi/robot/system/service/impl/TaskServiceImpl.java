package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import work.qimi.robot.system.mapper.TaskMapper;
import work.qimi.robot.system.model.entity.Task;
import work.qimi.robot.system.service.TaskService;
import org.springframework.stereotype.Service;

/**
 * (Task)表服务实现类
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:44
 */
@Service("taskService")
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements TaskService {

}

