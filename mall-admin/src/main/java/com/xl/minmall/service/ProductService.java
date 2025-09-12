package com.xl.minmall.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.pojo.Product;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService {
    
    /**
     * 添加商品
     * @param product 商品信息
     * @return 添加后的商品信息
     */
    Product addProduct(Product product);
    
    /**
     * 更新商品信息
     * @param product 商品信息
     * @return 更新后的商品信息
     */
    Product updateProduct(Product product);
    
    /**
     * 根据ID删除商品
     * @param id 商品ID
     * @return 是否删除成功
     */
    boolean deleteProduct(Long id);
    
    /**
     * 根据ID获取商品详情
     * @param id 商品ID
     * @return 商品详情
     */
    Product getProductById(Long id);
    
    /**
     * 分页查询商品列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param keyword 关键词
     * @param categoryId 分类ID
     * @return 商品分页列表
     */
    Page<Product> listProducts(Integer pageNum, Integer pageSize, String keyword, Long categoryId);
    
    /**
     * 更新商品状态（上架/下架）
     * @param id 商品ID
     * @param status 状态：0->下架；1->上架
     * @return 是否更新成功
     */
    boolean updateProductStatus(Long id, Integer status);
}