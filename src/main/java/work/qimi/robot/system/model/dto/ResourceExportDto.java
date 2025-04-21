package work.qimi.robot.system.model.dto;

import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.annotation.format.DateTimeFormat;
import cn.idev.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户导出视图对象
 *
 * @author haoxr
 * @since 2022/4/11 8:46
 */

@Data
@ColumnWidth(20)
public class ResourceExportDto {

    @ExcelProperty(value = "设备名称")
    private String name;

    @ExcelProperty(value = "设备数量")
    private Integer number;

    @ExcelProperty(value = "剩余数量")
    private Integer remainNum;

    @ExcelProperty(value = "存放位置")
    private String location;

    @ExcelProperty(value = "是否是消耗品")
    private Integer isSupplies;

    @ExcelProperty(value = "入库时间")
    @DateTimeFormat("yyyy/MM/dd HH:mm:ss")
    private LocalDateTime createTime;


}
