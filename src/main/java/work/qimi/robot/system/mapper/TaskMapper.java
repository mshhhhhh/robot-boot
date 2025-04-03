package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import work.qimi.robot.system.model.entity.Task;

import java.util.List;

/**
 * (Task)表数据库访问层
 *
 * @author mushenghuo
 * @since 2025-04-03 10:46:42
 */
@Mapper
public interface TaskMapper extends BaseMapper<Task> {


}

