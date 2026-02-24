package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.User;
import com.nongchanpin.warehouse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     * @param user 用户信息
     * @return 登录结果
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            return Result.success(loginUser);
        } else {
            return Result.fail("用户名或密码错误");
        }
    }

    /**
     * 获取用户列表
     * @return 用户列表
     */
    @GetMapping("/list")
    public Result list() {
        List<User> users = userService.list();
        return Result.success(users);
    }

    /**
     * 根据角色ID查询用户列表
     * @param roleId 角色ID
     * @return 用户列表
     */
    @GetMapping("/listByRole/{roleId}")
    public Result listByRole(@PathVariable Long roleId) {
        List<User> users = userService.getUserListByRoleId(roleId);
        return Result.success(users);
    }

    /**
     * 添加用户
     * @param user 用户信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        boolean success = userService.save(user);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 更新用户信息
     * @param user 用户信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody User user) {
        boolean success = userService.updateById(user);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除用户
     * @param id 用户ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = userService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }

    /**
     * 修改用户密码
     * @param userId 用户ID
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 修改结果
     */
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestParam Long userId, @RequestParam String oldPassword, @RequestParam String newPassword) {
        boolean success = userService.updatePassword(userId, oldPassword, newPassword);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("修改密码失败");
        }
    }

    /**
     * 重置用户密码
     * @param userId 用户ID
     * @param newPassword 新密码
     * @return 重置结果
     */
    @PutMapping("/resetPassword")
    public Result resetPassword(@RequestParam Long userId, @RequestParam String newPassword) {
        boolean success = userService.resetPassword(userId, newPassword);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("重置密码失败");
        }
    }
}
