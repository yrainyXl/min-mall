package com.xl.minmall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.mapper.ProductMapper;
import com.xl.minmall.pojo.Product;
import com.xl.minmall.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 商品服务实现类
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public Product addProduct(Product product) {
        if (product == null) {
            return null;
        }
        productMapper.insert(product);
        return product;
    }

    @Override
    public Product updateProduct(Product product) {
        if (product == null || product.getId() == null) {
            return null;
        }
        productMapper.updateById(product);
        return product;
    }

    @Override
    public boolean deleteProduct(Long id) {
        if (id == null) {
            return false;
        }
        return productMapper.deleteById(id) > 0;
    }

    @Override
    public Product getProductById(Long id) {
        if (id == null) {
            return null;
        }
        return productMapper.selectById(id);
    }

    @Override
    public Page<Product> listProducts(Integer pageNum, Integer pageSize, String keyword, Long categoryId) {
        Page<Product> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        
        // 添加查询条件
        if (StringUtils.hasText(keyword)) {
            queryWrapper.like("name", keyword).or().like("subtitle", keyword);
        }
        
        if (categoryId != null) {
            queryWrapper.eq("category_id", categoryId);
        }
        
        // 按创建时间降序排序
        queryWrapper.orderByDesc("create_time");
        
        return productMapper.selectPage(page, queryWrapper);
    }

    @Override
    public boolean updateProductStatus(Long id, Integer status) {
        if (id == null || status == null) {
            return false;
        }
        Product product = new Product();
        product.setId(id);
        product.setStatus(status);
        return productMapper.updateById(product) > 0;
    }
}