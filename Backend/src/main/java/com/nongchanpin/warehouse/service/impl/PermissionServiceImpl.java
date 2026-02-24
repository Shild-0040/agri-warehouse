package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.Permission;
import com.nongchanpin.warehouse.mapper.PermissionMapper;
import com.nongchanpin.warehouse.service.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Override
    public Permission getPermissionByCode(String permissionCode) {
        QueryWrapper<Permission> wrapper = new QueryWrapper<>();
        wrapper.eq("permission_code", permissionCode)
               .eq("is_deleted", 0);
        return getOne(wrapper);
    }

    @Override
    public List<Permission> getAllPermissions() {
        QueryWrapper<Permission> wrapper = new QueryWrapper<>();
        wrapper.eq("is_deleted", 0);
        return list(wrapper);
    }
}