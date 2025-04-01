package work.qimi.robot.system.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;


/**
 * 用户和角色关联表
 *
 * @author 木生火
 * @since 2025/3/20
 */
@TableName("sys_user_role")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRole {
    // 手动添加 Getter 以检查问题
    /**
     * 用户ID
     */
    @Getter
    private Long userId;

    /**
     * 角色ID
     */
    private Long roleId;


}