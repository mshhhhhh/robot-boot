package work.qimi.robot.system.model.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * (UserProject)实体类
 *
 * @author 木生火
 * @since 2025-03-16 19:45:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "UserProject", description = "")
public class UserProject implements Serializable {

    @Schema(description = "${column.comment}")
    private Long id;
    
    @Schema(description = "学生id")
    private Long userId;
    
    @Schema(description = "项目id")
    private Long projectId;
    

}

