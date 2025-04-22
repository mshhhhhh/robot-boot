package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import work.qimi.robot.system.mapper.TaskMapper;
import work.qimi.robot.system.model.entity.Task;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.MyTaskPageVo;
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

    /**
     * 获取我的任务分页信息
     *
     * @param query 分页信息
     * @return 我的任务分页信息
     */
    @Override
    public IPage<MyTaskPageVo> getMyTaskPageInfo(MyTaskPageQuery query) {

        return null;
    }
}

