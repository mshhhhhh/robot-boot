package work.qimi.robot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import work.qimi.robot.common.model.Option;
import work.qimi.robot.shared.auth.model.UserAuthInfo;
import work.qimi.robot.system.model.entity.User;
import work.qimi.robot.system.model.form.EmailForm;
import work.qimi.robot.system.model.form.UserForm;
import work.qimi.robot.system.model.form.UserRegisterForm;
import work.qimi.robot.system.model.query.TeacherPageQuery;
import work.qimi.robot.system.model.query.UserPageQuery;
import work.qimi.robot.system.model.vo.TeacherPageVo;
import work.qimi.robot.system.model.vo.UserInfoVo;
import work.qimi.robot.system.model.vo.UserPageVo;
import work.qimi.robot.system.model.vo.UserProfileVo;

import java.util.List;
import java.util.Map;

/**
 * 用户信息表(User)表服务接口
 *
 * @author mushenghuo
 * @since 2024-12-31 15:14:07
 */
public interface UserService extends IService<User> {


    UserAuthInfo getByUsername(String username);

    UserInfoVo getCurrentUserInfo();

    IPage<UserPageVo> getUserPageInfo(UserPageQuery query);

    UserProfileVo getUserProfile(Long userId);

    UserForm getUserFormData(Long userId);

    boolean saveUser(@Valid UserRegisterForm userRegisterForm);

    boolean updateUser(Long userId, @Valid UserForm userForm);

    boolean deleteUsers(String ids);

    List<Option<Long>> listTeacherOptions();

    boolean resetPassword(Long userId, String password);

    List<Option<Long>> listProjectStudentsOptions(String projectId);

    Integer getUserNum();

    Integer getTeacherStudent();

    List<Map<String, Object>> getEcharts(int days);

    IPage<TeacherPageVo> getAllTeacherAndMember(TeacherPageQuery query);

    boolean sendEmail(@Valid EmailForm emailForm);

    boolean forgetPassword(@Valid EmailForm emailForm);

    boolean removeMember(Long studentId);

    boolean quitTeacher();
}
