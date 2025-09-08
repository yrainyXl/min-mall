package com.xl.minmall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xl.minmall.mapper")
public class MinMallSpringBoot {
    public static void main(String[] args) {
        SpringApplication.run(MinMallSpringBoot.class, args);
    }

}
