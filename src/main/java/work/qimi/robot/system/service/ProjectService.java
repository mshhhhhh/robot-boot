package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectPageVo;

/**
 * (Project)表服务接口
 *
 * @author 木生火
 * @since 2025-03-16 17:17:38
 */
public interface ProjectService extends IService<Project> {

    IPage<ProjectPageVo> getProjectPageList(ProjectPageQuery query);
}

