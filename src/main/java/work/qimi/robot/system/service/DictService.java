package work.qimi.robot.system.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import work.qimi.robot.system.model.entity.Dict;
import work.qimi.robot.system.model.form.DictForm;
import work.qimi.robot.system.model.query.DictPageQuery;
import work.qimi.robot.system.model.vo.DictPageVO;
import work.qimi.robot.system.model.vo.DictVO;

import java.util.List;

/**
 * 字典业务接口
 *
 * @author 木生火
 * @since 日期
 */
public interface DictService extends IService<Dict> {


    /**
     *  获取字典列表（包含字典数据）
     *
     * @return 字典列表
     */
    List<DictVO> getAllDictWithData();

    /**
     * 字典分页列表
     *
     * @param queryParams 分页查询对象
     * @return 字典分页列表
     */
    Page<DictPageVO> getDictPage(DictPageQuery queryParams);

    /**
     * 获取字典表单详情
     *
     * @param id 字典ID
     * @return 字典表单
     */
    DictForm getDictForm(Long id);

    /**
     * 新增字典
     *
     * @param dictForm 字典表单
     * @return 是否成功
     */
    boolean saveDict(DictForm dictForm);

    /**
     * 修改字典
     *
     * @param id     字典ID
     * @param dictForm 字典表单
     * @return 是否成功
     */
    boolean updateDict(Long id, DictForm dictForm);

    /**
     * 删除字典
     *
     * @param ids 字典ID集合
     */
    void deleteDictByIds(List<String> ids);


}
