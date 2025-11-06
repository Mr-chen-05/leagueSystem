package com.bdqn.controller;


import com.bdqn.domain.vo.SquadUserVo;
import com.bdqn.result.Result;
import com.bdqn.service.ISquadService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 小组表 前端控制器
 * </p>
 *
 * @author luo
 * @since 2025-11-06
 */
@Tag(name = "小组接口")
@RestController
@RequestMapping("/squad")
@RequiredArgsConstructor
public class SquadController {

    private final ISquadService squadService;

    @GetMapping("/list")
    public Result<List<SquadUserVo>> list(@RequestParam(required = false) String name) {
        // 根据小组名称查询小组信息
        List<SquadUserVo> list = squadService.queryByName(name);
        return Result.success(list);
    }

    /**
     * 获取小组成员列表
     */
    @GetMapping("/{squadId}/members")
    public Result<List<SquadUserVo>> getMembers(@PathVariable Long squadId) {
        // 根据小组ID查询成员信息
        List<SquadUserVo> members = squadService.queryMembersBySquadId(squadId);
        return Result.success(members);
    }
}
