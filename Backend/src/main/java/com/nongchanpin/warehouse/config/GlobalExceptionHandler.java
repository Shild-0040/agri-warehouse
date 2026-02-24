package com.nongchanpin.warehouse.config;

import com.nongchanpin.warehouse.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * 统一处理系统异常，返回统一的Result格式
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理所有异常
     * @param e 异常对象
     * @return 统一的Result响应
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("系统异常：", e);
        return Result.fail("系统异常：" + e.getMessage());
    }

    /**
     * 处理IllegalArgumentException异常
     * @param e 异常对象
     * @return 统一的Result响应
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public Result handleIllegalArgumentException(IllegalArgumentException e) {
        log.warn("参数异常：", e);
        return Result.fail("参数异常：" + e.getMessage());
    }

    /**
     * 处理RuntimeException异常
     * @param e 异常对象
     * @return 统一的Result响应
     */
    @ExceptionHandler(RuntimeException.class)
    public Result handleRuntimeException(RuntimeException e) {
        log.error("运行时异常：", e);
        return Result.fail("运行时异常：" + e.getMessage());
    }
}
