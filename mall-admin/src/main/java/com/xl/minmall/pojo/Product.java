package com.xl.minmall.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品实体类
 */
@Data
@TableName("product")
public class Product {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    private String name;
    
    private String subtitle;
    
    private Long categoryId;
    
    private BigDecimal price;
    
    private Integer stock;
    
    private Integer status;
    
    private String pic;
    
    private String description;
    
    private Date createTime;
    
    private Date updateTime;
}