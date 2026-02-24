package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.Role;
import com.nongchanpin.warehouse.mapper.RoleMapper;
import com.nongchanpin.warehouse.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Override
    public Role getRoleByCode(String roleCode) {
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        wrapper.eq("role_code", roleCode)
               .eq("is_deleted", 0);
        return getOne(wrapper);
    }

    @Override
    public List<Role> getAllRoles() {
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        wrapper.eq("is_deleted", 0);
        return list(wrapper);
    }
}