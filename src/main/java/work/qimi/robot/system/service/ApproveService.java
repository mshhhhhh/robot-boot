package work.qimi.robot.system.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Approve;
import work.qimi.robot.system.model.query.ApprovePageQuery;
import work.qimi.robot.system.model.vo.ApprovePageVo;

/**
 * (Approve)表服务接口
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:46
 */
public interface ApproveService extends IService<Approve> {

    /**
     * 分页查询
     *
     * @param query 查询参数
     * @return 分页数据
     */
    Page<ApprovePageVo> getApprovePage(ApprovePageQuery query);
}
