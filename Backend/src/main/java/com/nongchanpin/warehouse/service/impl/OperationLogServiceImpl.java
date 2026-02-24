package com.nongchanpin.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongchanpin.warehouse.entity.OperationLog;
import com.nongchanpin.warehouse.mapper.OperationLogMapper;
import com.nongchanpin.warehouse.service.OperationLogService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLog> implements OperationLogService {

    @Override
    public void recordLog(Long userId, String username, String operation, String ipAddress, String remark) {
        OperationLog log = new OperationLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setOperation(operation);
        log.setIpAddress(ipAddress);
        log.setOperationTime(LocalDateTime.now());
        log.setRemark(remark);
        save(log);
    }

    @Override
    public List<OperationLog> getLogByUserId(Long userId, Integer pageSize, Integer pageNum) {
        Page<OperationLog> page = new Page<>(pageNum, pageSize);
        QueryWrapper<OperationLog> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
               .orderByDesc("operation_time");
        return page(page, wrapper).getRecords();
    }

    @Override
    public List<OperationLog> getAllLogs(Integer pageSize, Integer pageNum) {
        Page<OperationLog> page = new Page<>(pageNum, pageSize);
        QueryWrapper<OperationLog> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("operation_time");
        return page(page, wrapper).getRecords();
    }
}