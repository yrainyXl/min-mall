package com.xl.mall.exception.demo.common;

import lombok.Data;

@Data
public class ApiResponse<T> {

    private int code;
    private String message;
    private T data;

    protected ApiResponse() {
    }

    protected ApiResponse(int code, String message,T  data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> of(ApiCode apiCode, T data) {
        return new ApiResponse<T>(
                apiCode.getCode(),
                apiCode.getMessage(),
                data
        );
    }

    // 成功，使用默认提示
    public static <T> ApiResponse<T> success(T data) {
        return of(ApiCode.SUCCESS, data);
    }

    // 成功，自定义提示
    public static <T> ApiResponse<T> success(String message,T data) {
        return new ApiResponse<T>(
                ApiCode.SUCCESS.getCode(),
                message,
                data
        );
    }

    // 失败，使用默认提示
    public static <T> ApiResponse<T> fail(ApiCode apiCode) {
        return of(apiCode,null);
    }

    // 失败，自定义提示
    public static <T> ApiResponse<T> fail(ApiCode apiCode, String message) {
        return new ApiResponse<T>(
                apiCode.getCode(),
                message,
                null
        );
    }
}
