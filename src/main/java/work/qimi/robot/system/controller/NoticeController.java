package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.system.model.query.NoticePageQuery;
import work.qimi.robot.system.model.vo.UserNoticePageVo;
import work.qimi.robot.system.service.NoticeService;


/**
 * 通知公告前端控制层
 *
 * @author 木生火
 * @since 2025-01-12 22:28
 */
@Tag(name = "12.通知公告接口")
@RestController
@RequestMapping("/api/v1/notices")
@RequiredArgsConstructor
public class  NoticeController {

    private final NoticeService noticeService;

    @Operation(summary = "获取我的通知公告分页列表")
    @GetMapping("/my-page")
    public PageResult<UserNoticePageVo> getMyNoticePage(
            NoticePageQuery queryParams
    ) {
        IPage<UserNoticePageVo> result = noticeService.getMyNoticePage(queryParams);
        return PageResult.success(result);
    }
}
