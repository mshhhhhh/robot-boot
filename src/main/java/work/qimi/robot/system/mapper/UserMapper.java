package work.qimi.robot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.UserForm;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.UserPageVO;

/**
 * 用户持久层
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名获取认证信息
     *
     * @param username 用户名
     * @return 当前认证用户信息
     */
    UserAuthInfo getUserAuthInfo(String username);


    /**
     * 获取用户表单详情
     *
     * @param userId 用户ID
     * @return 用户表单详情
     */
    UserForm getUserFormData(Long userId);

    /**
     * @param objectPage 分页数据
     * @param query      查询条件
     * @return 分页结果
     */
    @Select("""
            select DISTINCT
                user.*
            from sys_user user
            
            left join sys_user_role user_role on user.id = user_role.user_id
            left join sys_role role on user_role.role_id = role.id
            
            WHERE (
                (#{query.flag} = 0 AND role.name = '教师')
                OR (#{query.flag} = 1 AND role.name IN ('学生', '队长'))
                OR (#{query.flag} IS NULL) -- 其他情况查询所有角色
            )
            
            
            """)
    IPage<UserPageVO> getUserPageInfo(Page<Object> objectPage, UserPageQuery query);

}
