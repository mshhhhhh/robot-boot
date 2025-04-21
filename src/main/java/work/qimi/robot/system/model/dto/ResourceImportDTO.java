package work.qimi.robot.system.model.dto;

import cn.idev.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 用户导入对象
 *
 * @author haoxr
 * @since 2022/4/10
 */
@Data
public class ResourceImportDTO {

    @ExcelProperty(value = "设备名称")
    private String name;

    @ExcelProperty(value = "设备数量")
    private Integer number;

//    @ExcelProperty(value = "剩余数量")
//    private Integer remainNum;

    @ExcelProperty(value = "存放位置")
    private String location;

    @ExcelProperty(value = "是否是消耗品")
    private Integer isSupplies;

//    @ExcelProperty("导入时间")
//    private LocalDateTime createTime;


}
