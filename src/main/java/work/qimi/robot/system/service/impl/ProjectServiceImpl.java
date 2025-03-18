package work.qimi.robot.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.system.mapper.ProjectMapper;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.ProjectPageVo;
import work.qimi.robot.system.service.ProjectService;

/**
 * (Project)表服务实现类
 *
 * @author 木生火
 * @since 2025-03-16 17:16:54
 */
@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectMapper, Project> implements ProjectService {
    @Autowired
    private ConverterUtil converterUtil;

    @Override
    public IPage<ProjectPageVo> getProjectPageList(ProjectPageQuery query) {
        Page<Project> projectPage = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper
                .like(query.getName() != null, Project::getName, query.getName())
                .eq(query.getTeacherId() != null, Project::getUserId, query.getTeacherId());
        Page<Project> page = this.page(projectPage, wrapper);
        return converterUtil.convertPage(page, ProjectPageVo.class);
    }
}

