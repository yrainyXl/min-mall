package com.xl.minmall.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xl.minmall.pojo.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品Mapper接口
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    
}