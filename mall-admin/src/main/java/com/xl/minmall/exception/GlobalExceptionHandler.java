package com.xl.minmall.exception;

import com.xl.minmall.common.ApiCode;
import com.xl.minmall.common.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    // 自定义异常处理
    @ExceptionHandler(BusinessException.class)
    public ApiResponse handleBusinessException(BusinessException e) {
        log.error("业务处理异常：{}", e.getMessage());
        return ApiResponse.fail(e.getApiCode(), e.getMessage());
    }


    // 处理参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> handleValidationException(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldError().getDefaultMessage();
        return ApiResponse.fail(ApiCode.BAD_REQUEST, msg);
    }

    // 处理空指针异常
    @ExceptionHandler(NullPointerException.class)
    public ApiResponse<?> handleNullPointerException(NullPointerException ex) {
        return ApiResponse.fail(ApiCode.INTERNAL_ERROR, "空指针异常，请联系管理员");
    }

    // 捕获所有其他异常
    @ExceptionHandler(Exception.class)
    public ApiResponse<?> handleException(Exception ex) {
        return ApiResponse.fail(ApiCode.INTERNAL_ERROR);
    }
}
