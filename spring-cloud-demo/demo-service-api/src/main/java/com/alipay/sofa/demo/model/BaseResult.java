package com.alipay.sofa.demo.model;

import lombok.Data;

/**
 * @author xueliu
 * @version BaseResult.java, v 0.1 2024-07-29 14:47 xueliu Exp $
 */
//@Data
public class BaseResult {

    private boolean success;

    private String code;

    private String message;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
