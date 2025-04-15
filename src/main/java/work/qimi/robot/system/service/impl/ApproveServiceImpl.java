package work.qimi.robot.system.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.qimi.robot.common.utils.ConverterUtil;
import work.qimi.robot.core.security.util.SecurityUtils;
import work.qimi.robot.system.mapper.ApproveMapper;
import work.qimi.robot.system.model.entity.Approve;
import work.qimi.robot.system.model.query.ApprovePageQuery;
import work.qimi.robot.system.model.vo.ApprovePageVo;
import work.qimi.robot.system.service.ApproveService;
import work.qimi.robot.system.service.RoleService;
import work.qimi.robot.system.service.UserRoleService;
import work.qimi.robot.system.service.UserService;


/**
 * (Approve)表服务实现类
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:48
 */
@Service("approveService")
public class ApproveServiceImpl extends ServiceImpl<ApproveMapper, Approve> implements ApproveService {

    @Autowired
    private ConverterUtil converterUtil;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRoleService userRoleService;
    @Autowired
    private RoleService roleService;

    /**
     * 分页查询
     *
     * @param query 查询参数
     * @return 分页数据
     */
    @Override
    public Page<ApprovePageVo> getApprovePage(ApprovePageQuery query) {
        Page<Approve> page = new Page<>(query.getPageNum(), query.getPageSize());

        LambdaQueryWrapper<Approve> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getTitle() != null, Approve::getTitle, query.getTitle());
        wrapper.between(!query.getTimes().isEmpty(), Approve::getCreateTime, query.getTimes().get(0), query.getTimes().get(1));

        // 获取当前用户id
        Long userId = SecurityUtils.getUserId();

        if (query.getFlag() == 0) {
            // 管理员可以看到自己需要处理的借用审批
            wrapper.eq(Approve::getApproverId, userId);

        } else if (query.getFlag() == 1) {
            // 教师的人员流动审批
            wrapper.eq(Approve::getUserId, userId);

        } else if (query.getFlag() == 2) {
            // 教师的设备借用审批
            wrapper.eq(Approve::getUserId, userId);

        } else if (query.getFlag() == 3) {
            // 教师的项目成员审批
            wrapper.eq(Approve::getUserId, userId);

        } else {
            // 学生的被老师邀请进项目的审批
            wrapper.eq(Approve::getUserId, userId);
        }


        Page<Approve> approvePage = this.page(page, wrapper);

        return converterUtil.convertPage(approvePage, ApprovePageVo.class);
    }
}
