package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.system.model.dto.ResourceExportDto;
import work.qimi.robot.system.model.entity.Resource;
import work.qimi.robot.system.model.form.ResourceFrom;
import work.qimi.robot.system.model.query.ResourcePageQuery;
import work.qimi.robot.system.model.vo.ResourcePageVo;

import java.util.List;
import java.util.Map;

/**
 * (Resource)表服务接口
 *
 * @author 木生火
 * @since 2025-03-16 19:45:28
 */
public interface ResourceService extends IService<Resource> {

    /**
     * 管理员获取资源列表
     *
     * @param resourcePageQuery 查询条件
     * @return 分页结果
     */
    IPage<ResourcePageVo> getAllResourcePage(ResourcePageQuery resourcePageQuery);

    /**
     * 获取资源表单
     * @param resourceId 资源id
     * @return 表单数据
     */
    ResourceFrom getResourceFormData(Long resourceId);

    /**
     * 修改资源
     * @param resourceFrom 资源信息
     * @return 是否成功
     */
    boolean updateResource(@Valid ResourceFrom resourceFrom);

    /**
     * 删除资源
     * @param ids 资源id
     * @return 结果
     */
    boolean deleteResources(String ids);


    /**
     * 添加资源
     * @param resourceFrom 资源信息
     * @return 是否成功
     */
    boolean saveResource(@Valid ResourceFrom resourceFrom);

    /**
     * 获取资源下拉列表
     * @return 下拉选项
     */
    List<Option<Long>> listResourceOptions();

    /**
     * 导出
     * @param query 查询参数
     * @return 导出列表
     */
    List<ResourceExportDto> listExportResource(ResourcePageQuery query);

    /**
     * 获取管理员首页资源使用与剩余数量的饼图
     * @return key-value
     */
    Map<String, Integer> getPie();
}

