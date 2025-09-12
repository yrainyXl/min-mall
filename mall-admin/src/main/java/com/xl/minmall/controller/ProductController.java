package com.xl.minmall.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.common.ApiCode;
import com.xl.minmall.common.ApiResponse;
import com.xl.minmall.exception.BusinessException;
import com.xl.minmall.pojo.Product;
import com.xl.minmall.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 商品管理控制器
 */
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 添加商品
     */
    @PostMapping("/create")
    public ApiResponse<Product> createProduct(@RequestBody Product product) {
        if (product == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品信息不能为空");
        }
        Product result = productService.addProduct(product);
        return ApiResponse.success(result);
    }

    /**
     * 更新商品
     */
    @PostMapping("/update")
    public ApiResponse<Product> updateProduct(@RequestBody Product product) {
        if (product == null || product.getId() == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品ID不能为空");
        }
        Product result = productService.updateProduct(product);
        if (result == null) {
            throw new BusinessException(ApiCode.NOT_FOUND, "商品不存在");
        }
        return ApiResponse.success(result);
    }

    /**
     * 删除商品
     */
    @PostMapping("/delete/{id}")
    public ApiResponse<Boolean> deleteProduct(@PathVariable Long id) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品ID不能为空");
        }
        boolean result = productService.deleteProduct(id);
        if (!result) {
            throw new BusinessException(ApiCode.NOT_FOUND, "商品不存在或删除失败");
        }
        return ApiResponse.success(true);
    }

    /**
     * 获取商品详情
     */
    @GetMapping("/detail/{id}")
    public ApiResponse<Product> getProductDetail(@PathVariable Long id) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品ID不能为空");
        }
        Product product = productService.getProductById(id);
        if (product == null) {
            throw new BusinessException(ApiCode.NOT_FOUND, "商品不存在");
        }
        return ApiResponse.success(product);
    }

    /**
     * 分页查询商品列表
     */
    @GetMapping("/list")
    public ApiResponse<Page<Product>> listProducts(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "categoryId", required = false) Long categoryId) {
        Page<Product> productList = productService.listProducts(pageNum, pageSize, keyword, categoryId);
        return ApiResponse.success(productList);
    }

    /**
     * 更新商品上架状态
     */
    @PostMapping("/updateStatus/{id}")
    public ApiResponse<Boolean> updateProductStatus(
            @PathVariable Long id,
            @RequestParam("status") Integer status) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品ID不能为空");
        }
        if (status == null || (status != 0 && status != 1)) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "商品状态不正确");
        }
        boolean result = productService.updateProductStatus(id, status);
        if (!result) {
            throw new BusinessException(ApiCode.NOT_FOUND, "商品不存在或更新失败");
        }
        return ApiResponse.success(true);
    }
}