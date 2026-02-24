package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.Permission;
import com.nongchanpin.warehouse.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 获取所有权限列表
     * @return 权限列表
     */
    @GetMapping("/list")
    public Result list() {
        List<Permission> permissions = permissionService.getAllPermissions();
        return Result.success(permissions);
    }

    /**
     * 根据权限编码查询权限
     * @param permissionCode 权限编码
     * @return 权限信息
     */
    @GetMapping("/getByCode/{permissionCode}")
    public Result getByCode(@PathVariable String permissionCode) {
        Permission permission = permissionService.getPermissionByCode(permissionCode);
        if (permission != null) {
            return Result.success(permission);
        } else {
            return Result.fail("权限不存在");
        }
    }

    /**
     * 添加权限
     * @param permission 权限信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody Permission permission) {
        boolean success = permissionService.save(permission);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 更新权限信息
     * @param permission 权限信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody Permission permission) {
        boolean success = permissionService.updateById(permission);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除权限
     * @param id 权限ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = permissionService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}