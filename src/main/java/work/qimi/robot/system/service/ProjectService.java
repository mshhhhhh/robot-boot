package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.system.model.entity.Project;
import work.qimi.robot.system.model.form.ProjectForm;
import work.qimi.robot.system.model.form.StartProjectForm;
import work.qimi.robot.system.model.query.ProjectPageQuery;
import work.qimi.robot.system.model.vo.*;

import java.util.List;
import java.util.Map;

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
     *
     * @param projectId 项目id
     * @return 表单数据
     */
    ProjectForm getProjectFormData(Long projectId);

    /**
     * 更新项目表单数据
     *
     * @param projectForm 表单数据
     * @return 是否更新成功
     */
    boolean updateProject(@Valid ProjectForm projectForm);

    /**
     * 删除项目
     *
     * @param idsStr 项目id字符串
     * @return 是否删除成功
     */
    boolean deleteProjects(String idsStr);

    /**
     * 获取教师总数,项目总数,项目成员总数,归档项目占总项目比例
     *
     * @return 项目总数等
     */
    Map<String, Integer> getTotal();

    /**
     * 获取项目成员信息
     *
     * @param projectId 项目id
     * @return 项目成员信息
     */
    List<UserProjectListVo> getUserListData(Long projectId);

    /**
     * 新增项目
     *
     * @param projectForm 项目表单
     * @return 是否新增成功
     */
    boolean saveProject(@Valid ProjectForm projectForm);

    /**
     * 设置队长
     *
     * @param projectId 项目id
     * @param userId    用户id
     * @return 是否成功
     */
    boolean setCaptain(Long projectId, Long userId);

    /**
     * 项目下拉列表
     *
     * @return 项目下拉列表
     */
    List<Option<Long>> listProjectOptions();

    /**
     * 获取管理员首页每日增加的项目数量折线图/柱状图
     *
     * @param days 天数
     * @return
     */
    List<Map<String, Object>> getEcharts(int days);

    /**
     * 教师首页获取我的项目数量
     *
     * @return 数量
     */
    Integer getTeacherProject();

    /**
     * 学生首页获取我参与过的项目数量
     *
     * @return 数量
     */
    Integer getStudentProject();

    /**
     * 归档项目
     *
     * @param projectId 项目id
     * @return 是否成功
     */
    boolean archiveProject(String projectId);

    /**
     * 启动项目
     *
     * @param projectId 项目id
     * @return 是否成功
     */
    boolean startProject(Long projectId, StartProjectForm startProjectForm);

    /**
     * 教师查看某个项目下的某个成员的具体任务
     * @param projectId 项目id
     * @param studentId 学生id
     * @return 任务列表
     */
    List<TaskVo> getTaskDetail(Long projectId, String studentId);

    /**
     * 学生查看自己参与的项目
     * @param query 查询条件
     * @return 项目分页信息
     */
    IPage<ProjectPageVo> getMyProject(ProjectPageQuery query);

    /**
     * 获取我的项目下拉列表
     * @return 下拉列表
     */
    List<Option<Long>> getMyProjectList();

    /**
     * 队长获取我的担任队长的项目的下拉列表
     * @param flag 判断历史项目还是当前进行中的项目
     * @return 下拉列表
     */
    List<ProjectVo> getMyCaptainProjectList(Integer flag);

    /**
     * 获取项目节点下拉列表
     * @return 下拉列表
     */
    List<ProjectNodeVo> getProjectNodeList(Long projectId);

    /**
     * 获取项目成员下拉列表
     * @return 下拉列表
     */
    List<StudentVo> getProjectMemberList(Long projectId);

    /**
     * 退出项目
     * @param projectId 项目id
     * @return 是否成功
     */
    boolean quitProject(Long projectId);

    /**
     * 教师移除项目成员
     * @param projectId 项目id
     * @param userId 用户id
     * @return 是否成功
     */
    boolean removeProject(Long projectId, Long userId);
}

