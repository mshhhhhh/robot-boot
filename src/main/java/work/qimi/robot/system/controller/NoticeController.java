package work.qimi.robot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import work.qimi.robot.common.result.PageResult;
import work.qimi.robot.common.result.Result;
import work.qimi.robot.system.model.form.NoticeForm;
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

    @Operation(summary = "已读单条消息")
    @GetMapping("/read/{noticeId}")
    public Result<?> readNotice(@PathVariable Long noticeId) {
        return Result.judge(noticeService.readNotice(noticeId));
    }

    @Operation(summary = "一键已读")
    @PostMapping("/readAll")
    public Result<?> readAll() {
        return Result.judge(noticeService.readAll());
    }

    @Operation(summary = "删除消息")
    @DeleteMapping("/{ids}")
//    @Log(value = "删除用户", module = LogModuleEnum.USER)
    public Result<Void> deleteUsers(
            @Parameter(description = "消息id，多个以英文逗号(,)分割") @PathVariable String ids
    ) {
        boolean result = noticeService.deleteNotices(ids);
        return Result.judge(result);
    }

    @Operation(summary = "发消息")
    @PostMapping("/sendNotice")
    public Result<?> sendNotice(@RequestBody @Valid NoticeForm noticeForm) {
        return Result.judge(noticeService.sendNotice(noticeForm));
    }


}
