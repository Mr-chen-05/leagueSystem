package com.bdqn.controller;

import com.bdqn.domain.po.User;
import com.bdqn.result.Result;
import com.bdqn.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 成员管理控制器
 */
@Tag(name = "成员接口")
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final IUserService userService;

    /**
     * 新增成员
     */
    @Operation(summary = "新增成员")
    @PostMapping
    public Result<Boolean> add(@RequestBody User user) {
        boolean saved = userService.save(user);
        return Result.success(saved);
    }

    /**
     * 删除成员
     */
    @Operation(summary = "删除成员")
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean removed = userService.removeById(id);
        return Result.success(removed);
    }


}