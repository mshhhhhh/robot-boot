package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.form.ResourceFrom;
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

    /**
     * 获取项目表单数据
     * @param projectId 项目id
     * @return 表单数据
     */
    ProjectForm getProjectFormData(Long projectId);

    /**
     * 更新项目表单数据
     * @param projectForm 表单数据
     * @return 是否更新成功
     */
    boolean updateProject(@Valid ProjectForm projectForm);

    /**
     * 删除项目
     * @param idsStr 项目id字符串
     * @return 是否删除成功
     */
    boolean deleteProjects(String idsStr);
}

