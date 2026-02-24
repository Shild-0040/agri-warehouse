package com.nongchanpin.warehouse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nongchanpin.warehouse.entity.OperationLog;

import java.util.List;

public interface OperationLogService extends IService<OperationLog> {
    /**
     * 记录操作日志
     * @param userId 用户ID
     * @param username 用户名
     * @param operation 操作内容
     * @param ipAddress IP地址
     * @param remark 备注
     */
    void recordLog(Long userId, String username, String operation, String ipAddress, String remark);

    /**
     * 根据用户ID查询操作日志
     * @param userId 用户ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 操作日志列表
     */
    List<OperationLog> getLogByUserId(Long userId, Integer pageSize, Integer pageNum);

    /**
     * 查询所有操作日志
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 操作日志列表
     */
    List<OperationLog> getAllLogs(Integer pageSize, Integer pageNum);
}