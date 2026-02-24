package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.Role;
import com.nongchanpin.warehouse.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 获取所有角色列表
     * @return 角色列表
     */
    @GetMapping("/list")
    public Result list() {
        List<Role> roles = roleService.getAllRoles();
        return Result.success(roles);
    }

    /**
     * 根据角色编码查询角色
     * @param roleCode 角色编码
     * @return 角色信息
     */
    @GetMapping("/getByCode/{roleCode}")
    public Result getByCode(@PathVariable String roleCode) {
        Role role = roleService.getRoleByCode(roleCode);
        if (role != null) {
            return Result.success(role);
        } else {
            return Result.fail("角色不存在");
        }
    }

    /**
     * 添加角色
     * @param role 角色信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody Role role) {
        boolean success = roleService.save(role);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("添加失败");
        }
    }

    /**
     * 更新角色信息
     * @param role 角色信息
     * @return 更新结果
     */
    @PutMapping("/update")
    public Result update(@RequestBody Role role) {
        boolean success = roleService.updateById(role);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除角色
     * @param id 角色ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        boolean success = roleService.removeById(id);
        if (success) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}