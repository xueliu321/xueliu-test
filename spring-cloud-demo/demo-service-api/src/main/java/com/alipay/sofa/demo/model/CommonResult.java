package com.alipay.sofa.demo.model;

import lombok.Data;

/**
 * @author xueliu
 * @version CommonResult.java, v 0.1 2024-07-29 14:48 xueliu Exp $
 */
//@Data
public class CommonResult<T> extends BaseResult {
    // private T data;

    public static <T> CommonResult<T> buildSuccess() {
        CommonResult<T> response = new CommonResult<>();
        response.setSuccess(true);
        response.setCode("success");
        return response;
    }

    public static <T> CommonResult<T> buildSuccess(String message) {
        CommonResult<T> response = new CommonResult<>();
        response.setSuccess(true);
        response.setCode("success");
        response.setMessage(message);
        return response;
    }

    public static <T> CommonResult<T> buildFail() {
        CommonResult<T> response = new CommonResult<>();
        response.setSuccess(false);
        return response;
    }

    public static <T> CommonResult<T> buildFail(String message) {
        CommonResult<T> response = new CommonResult<>();
        response.setSuccess(false);
        response.setCode("fail");
        response.setMessage(message);
        return response;
    }
}
