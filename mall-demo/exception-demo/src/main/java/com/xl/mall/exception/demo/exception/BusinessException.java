package com.xl.mall.exception.demo.exception;

import com.xl.mall.exception.demo.common.ApiCode;

public class BusinessException extends RuntimeException{

    private ApiCode apiCode;

    public BusinessException(ApiCode apiCode, String message) {
        super(message);
        this.apiCode = apiCode;
    }

    public BusinessException(ApiCode apiCode) {
        super(apiCode.getMessage());
        this.apiCode = apiCode;
    }
    public ApiCode getApiCode() {
        return apiCode;
    }
}
