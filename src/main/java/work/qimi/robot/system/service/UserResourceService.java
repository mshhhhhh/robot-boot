package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.system.model.entity.UserResource;
import work.qimi.robot.system.model.form.ResourceBorrowFrom;
import work.qimi.robot.system.model.query.UserResourcePageQuery;
import work.qimi.robot.system.model.vo.UserResourcePageVo;

/**
 * (UserResource)表服务接口
 *
 * @author 木生火
 * @since 2025-03-16 19:45:26
 */
public interface UserResourceService extends IService<UserResource> {

    /**
     * 借用资源
     * @param resourceBorrowFrom 资源借用表单
     * @return 是否成功
     */
    boolean borrowResource(@Valid ResourceBorrowFrom resourceBorrowFrom);


    /**
     * 归还资源
     * @param userResourceId 归还资源id
     * @return 是否成功
     */
    boolean returnResource(Long userResourceId);

    /**
     * 获取借用记录分页列表
     * @param userResourcePageQuery 借用记录分页查询参数
     * @return 借用记录分页列表
     */
    IPage<UserResourcePageVo> getAllUserResourcePage(UserResourcePageQuery userResourcePageQuery);

    /**
     * 催还
     * @param userResourceId 借用记录id
     * @return 是否成功
     */
    boolean urgeReturn(Long userResourceId);
}

