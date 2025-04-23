package work.qimi.robot.system.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.system.model.entity.Approve;
import work.qimi.robot.system.model.form.ApproveForm;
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

    /**
     * 通过审批
     *
     * @param approveId id
     * @return 是否成功
     */
    boolean accessApprove(Long approveId);

    /**
     * 拒绝审批
     *
     * @param approveId id
     * @return 是否成功
     */
    boolean refuseApprove(Long approveId);

    /**
     * 发起审批
     *
     * @param approveForm 审批表单
     * @return 是否成功
     */
    boolean sendApprove(@Valid ApproveForm approveForm);

    /**
     * 学生获取设备借用审批
     * @param query 查询条件
     * @return 审批信息
     */
    IPage<ApprovePageVo> getResourceApprove(ApprovePageQuery query);
}
