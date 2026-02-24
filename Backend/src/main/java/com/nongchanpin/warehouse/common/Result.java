package com.nongchanpin.warehouse.common;

import lombok.Data;

@Data
public class Result {
    private Integer code; // 0 成功，1 失败
    private String message;
    private Object data;

    public static Result success() {
        Result result = new Result();
        result.setCode(0);
        result.setMessage("成功");
        return result;
    }

    public static Result success(Object data) {
        Result result = new Result();
        result.setCode(0);
        result.setMessage("成功");
        result.setData(data);
        return result;
    }

    public static Result fail(String message) {
        Result result = new Result();
        result.setCode(1);
        result.setMessage(message);
        return result;
    }
}
