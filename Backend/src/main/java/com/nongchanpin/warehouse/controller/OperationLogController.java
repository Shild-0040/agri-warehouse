package com.nongchanpin.warehouse.controller;

import com.nongchanpin.warehouse.common.Result;
import com.nongchanpin.warehouse.entity.OperationLog;
import com.nongchanpin.warehouse.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/operationLog")
public class OperationLogController {

    @Autowired
    private OperationLogService operationLogService;

    /**
     * 根据用户ID查询操作日志
     * @param userId 用户ID
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 操作日志列表
     */
    @GetMapping("/listByUserId/{userId}")
    public Result listByUserId(@PathVariable Long userId, @RequestParam Integer pageSize, @RequestParam Integer pageNum) {
        List<OperationLog> logs = operationLogService.getLogByUserId(userId, pageSize, pageNum);
        return Result.success(logs);
    }

    /**
     * 查询所有操作日志
     * @param pageSize 每页大小
     * @param pageNum 页码
     * @return 操作日志列表
     */
    @GetMapping("/listAll")
    public Result listAll(@RequestParam Integer pageSize, @RequestParam Integer pageNum) {
        List<OperationLog> logs = operationLogService.getAllLogs(pageSize, pageNum);
        return Result.success(logs);
    }

    /**
     * 记录操作日志
     * @param userId 用户ID
     * @param username 用户名
     * @param operation 操作内容
     * @param ipAddress IP地址
     * @param remark 备注
     * @return 记录结果
     */
    @PostMapping("/record")
    public Result record(@RequestParam Long userId, @RequestParam String username, @RequestParam String operation, @RequestParam String ipAddress, @RequestParam String remark) {
        operationLogService.recordLog(userId, username, operation, ipAddress, remark);
        return Result.success();
    }
}