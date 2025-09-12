package com.xl.minmall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.mapper.ProductCategoryMapper;
import com.xl.minmall.pojo.ProductCategory;
import com.xl.minmall.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品分类服务实现类
 */
@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {

    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Override
    public ProductCategory addCategory(ProductCategory productCategory) {
        if (productCategory == null) {
            return null;
        }
        productCategoryMapper.insert(productCategory);
        return productCategory;
    }

    @Override
    public ProductCategory updateCategory(ProductCategory productCategory) {
        if (productCategory == null || productCategory.getId() == null) {
            return null;
        }
        productCategoryMapper.updateById(productCategory);
        return productCategory;
    }

    @Override
    public boolean deleteCategory(Long id) {
        if (id == null) {
            return false;
        }
        return productCategoryMapper.deleteById(id) > 0;
    }

    @Override
    public ProductCategory getCategoryById(Long id) {
        if (id == null) {
            return null;
        }
        return productCategoryMapper.selectById(id);
    }

    @Override
    public Page<ProductCategory> listCategories(Integer pageNum, Integer pageSize, Long parentId) {
        Page<ProductCategory> page = new Page<>(pageNum, pageSize);
        QueryWrapper<ProductCategory> queryWrapper = new QueryWrapper<>();
        
        if (parentId != null) {
            queryWrapper.eq("parent_id", parentId);
        }
        
        // 按排序字段升序排列
        queryWrapper.orderByAsc("sort");
        
        return productCategoryMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<ProductCategory> listRootCategories() {
        QueryWrapper<ProductCategory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("parent_id", 0);
        queryWrapper.eq("status", 1); // 只查询启用状态的分类
        queryWrapper.orderByAsc("sort");
        return productCategoryMapper.selectList(queryWrapper);
    }

    @Override
    public List<ProductCategory> listChildCategories(Long parentId) {
        if (parentId == null) {
            return null;
        }
        QueryWrapper<ProductCategory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("parent_id", parentId);
        queryWrapper.eq("status", 1); // 只查询启用状态的分类
        queryWrapper.orderByAsc("sort");
        return productCategoryMapper.selectList(queryWrapper);
    }

    @Override
    public boolean updateCategoryStatus(Long id, Integer status) {
        if (id == null || status == null) {
            return false;
        }
        ProductCategory category = new ProductCategory();
        category.setId(id);
        category.setStatus(status);
        return productCategoryMapper.updateById(category) > 0;
    }
}