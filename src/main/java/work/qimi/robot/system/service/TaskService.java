package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Task;
import work.qimi.robot.system.model.query.CaptainTaskPageQuery;
import work.qimi.robot.system.model.form.GiveTaskForm;
import work.qimi.robot.system.model.query.MyTaskPageQuery;
import work.qimi.robot.system.model.vo.CaptainTaskPageVo;
import work.qimi.robot.system.model.vo.MyTaskPageVo;

import java.util.Map;

/**
 * (Task)表服务接口
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:43
 */
public interface TaskService extends IService<Task> {

    /**
     * 获取我的任务分页信息
     *
     * @param query 分页信息
     * @return 我的任务分页信息
     */
    IPage<MyTaskPageVo> getMyTaskPageInfo(MyTaskPageQuery query);

    /**
     * 点击开始任务的按钮
     *
     * @param taskId 任务id
     * @return
     */
    Boolean startTask(String taskId,Integer flag);

    /**
     * 获取队长已分配任务分页信息
     *
     * @param query 分页信息
     * @return 队长已分配任务分页信息
     */
    IPage<CaptainTaskPageVo> getCaptainTaskPageInfo(CaptainTaskPageQuery query);

    /**
     * 分配任务
     * @param form 分配任务信息
     * @return
     */
    boolean giveTask(GiveTaskForm form);

    /**
     * 修改任务
     * @param form 修改任务信息
     * @return
     */
    boolean updateTask(GiveTaskForm form);

    /**
     * 删除任务
     * @param taskId 任务id
     * @return
     */
    boolean deleteTask(String taskId);

    /**
     * 学生首页获取我的任务数量
     * @return 数量
     */
    Integer getMyTaskNum();

    /**
     * 学生首页已完成的任务数与未完成的任务数量饼图
     * @return map
     */
    Map<String, Integer> getPie();
}

