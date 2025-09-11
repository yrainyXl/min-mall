package com.xl.mall.exception.demo.controller;

import com.xl.mall.exception.demo.common.ApiCode;
import com.xl.mall.exception.demo.common.ApiResponse;
import com.xl.mall.exception.demo.exception.BusinessException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试异常处理和参数返回
 */
@RestController
public class TestController {


    @RequestMapping("/testSuccess")
    public ApiResponse testSuccess() {
        return ApiResponse.success(null);
    }

    @RequestMapping("/testFail")
    public ApiResponse testFail() {
        throw new BusinessException(ApiCode.BUSINESS_ERROR);
    }

    @RequestMapping("/testFail2")
    public ApiResponse testFail2() {
        throw new BusinessException(ApiCode.BUSINESS_ERROR, "业务处理超时");
    }

    @RequestMapping("/testOtherError")
    public ApiResponse testOtherError(){
        int i = 1/0;
        return ApiResponse.success(null);
    }
}
