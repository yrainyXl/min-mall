package com.xl.minmall.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.pojo.ProductCategory;

import java.util.List;

/**
 * 商品分类服务接口
 */
public interface ProductCategoryService {
    
    /**
     * 添加商品分类
     * @param productCategory 商品分类信息
     * @return 添加后的商品分类信息
     */
    ProductCategory addCategory(ProductCategory productCategory);
    
    /**
     * 更新商品分类
     * @param productCategory 商品分类信息
     * @return 更新后的商品分类信息
     */
    ProductCategory updateCategory(ProductCategory productCategory);
    
    /**
     * 根据ID删除商品分类
     * @param id 商品分类ID
     * @return 是否删除成功
     */
    boolean deleteCategory(Long id);
    
    /**
     * 根据ID获取商品分类详情
     * @param id 商品分类ID
     * @return 商品分类详情
     */
    ProductCategory getCategoryById(Long id);
    
    /**
     * 分页查询商品分类列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param parentId 父分类ID
     * @return 商品分类分页列表
     */
    Page<ProductCategory> listCategories(Integer pageNum, Integer pageSize, Long parentId);
    
    /**
     * 获取所有一级分类
     * @return 一级分类列表
     */
    List<ProductCategory> listRootCategories();
    
    /**
     * 获取指定父分类下的所有子分类
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    List<ProductCategory> listChildCategories(Long parentId);
    
    /**
     * 更新商品分类状态
     * @param id 商品分类ID
     * @param status 状态：0->禁用；1->启用
     * @return 是否更新成功
     */
    boolean updateCategoryStatus(Long id, Integer status);
}