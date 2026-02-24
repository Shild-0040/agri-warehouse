package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.Role;

import java.util.List;

public interface RoleService extends IService<Role> {
    /**
     * 根据角色编码查询角色
     * @param roleCode 角色编码
     * @return 角色信息
     */
    Role getRoleByCode(String roleCode);

    /**
     * 获取所有角色列表
     * @return 角色列表
     */
    List<Role> getAllRoles();
}