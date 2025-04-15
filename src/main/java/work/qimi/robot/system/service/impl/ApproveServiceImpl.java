package work.qimi.robot.system.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import work.qimi.robot.system.mapper.ApproveMapper;
import work.qimi.robot.system.mapper.DictDataMapper;
import work.qimi.robot.system.model.entity.Approve;
import work.qimi.robot.system.model.entity.DictData;
import work.qimi.robot.system.service.ApproveService;


/**
 * (Approve)表服务实现类
 *
 * @author mushenghuo
 * @since 2025-04-15 09:42:48
 */
@Service("approveService")
public class ApproveServiceImpl extends ServiceImpl<ApproveMapper, Approve> implements ApproveService {


}
