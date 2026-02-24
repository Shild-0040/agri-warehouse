package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.User;
import com.nongchanpin.warehouse.mapper.UserMapper;
import com.nongchanpin.warehouse.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username)
               .eq("password", password)
               .eq("is_deleted", 0);
        return getOne(wrapper);
    }

    @Override
    public List<User> getUserListByRoleId(Long roleId) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("role_id", roleId)
               .eq("is_deleted", 0);
        return list(wrapper);
    }

    @Override
    public boolean updatePassword(Long userId, String oldPassword, String newPassword) {
        // 验证用户是否存在
        User user = getById(userId);
        if (user == null || user.getIsDeleted() == 1) {
            return false;
        }

        // 验证旧密码是否正确
        if (!user.getPassword().equals(oldPassword)) {
            return false;
        }

        // 更新密码
        user.setPassword(newPassword);
        return updateById(user);
    }

    @Override
    public boolean resetPassword(Long userId, String newPassword) {
        // 验证用户是否存在
        User user = getById(userId);
        if (user == null || user.getIsDeleted() == 1) {
            return false;
        }

        // 重置密码
        user.setPassword(newPassword);
        return updateById(user);
    }
}
