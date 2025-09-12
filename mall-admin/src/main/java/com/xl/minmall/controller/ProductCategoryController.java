package com.xl.minmall.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xl.minmall.common.ApiCode;
import com.xl.minmall.common.ApiResponse;
import com.xl.minmall.exception.BusinessException;
import com.xl.minmall.pojo.ProductCategory;
import com.xl.minmall.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品分类管理控制器
 */
@RestController
@RequestMapping("/product/category")
public class ProductCategoryController {

    @Autowired
    private ProductCategoryService productCategoryService;

    /**
     * 添加商品分类
     */
    @PostMapping("/create")
    public ApiResponse<ProductCategory> createCategory(@RequestBody ProductCategory productCategory) {
        if (productCategory == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类信息不能为空");
        }
        ProductCategory result = productCategoryService.addCategory(productCategory);
        return ApiResponse.success(result);
    }

    /**
     * 更新商品分类
     */
    @PostMapping("/update")
    public ApiResponse<ProductCategory> updateCategory(@RequestBody ProductCategory productCategory) {
        if (productCategory == null || productCategory.getId() == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类ID不能为空");
        }
        ProductCategory result = productCategoryService.updateCategory(productCategory);
        if (result == null) {
            throw new BusinessException(ApiCode.NOT_FOUND, "分类不存在");
        }
        return ApiResponse.success(result);
    }

    /**
     * 删除商品分类
     */
    @PostMapping("/delete/{id}")
    public ApiResponse<Boolean> deleteCategory(@PathVariable Long id) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类ID不能为空");
        }
        boolean result = productCategoryService.deleteCategory(id);
        if (!result) {
            throw new BusinessException(ApiCode.NOT_FOUND, "分类不存在或删除失败");
        }
        return ApiResponse.success(true);
    }

    /**
     * 获取商品分类详情
     */
    @GetMapping("/detail/{id}")
    public ApiResponse<ProductCategory> getCategoryDetail(@PathVariable Long id) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类ID不能为空");
        }
        ProductCategory category = productCategoryService.getCategoryById(id);
        if (category == null) {
            throw new BusinessException(ApiCode.NOT_FOUND, "分类不存在");
        }
        return ApiResponse.success(category);
    }

    /**
     * 分页查询商品分类列表
     */
    @GetMapping("/list")
    public ApiResponse<Page<ProductCategory>> listCategories(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "parentId", required = false) Long parentId) {
        Page<ProductCategory> categoryList = productCategoryService.listCategories(pageNum, pageSize, parentId);
        return ApiResponse.success(categoryList);
    }

    /**
     * 获取所有一级分类
     */
    @GetMapping("/listRoot")
    public ApiResponse<List<ProductCategory>> listRootCategories() {
        List<ProductCategory> rootCategories = productCategoryService.listRootCategories();
        return ApiResponse.success(rootCategories);
    }

    /**
     * 获取指定父分类下的所有子分类
     */
    @GetMapping("/listChildren/{parentId}")
    public ApiResponse<List<ProductCategory>> listChildCategories(@PathVariable Long parentId) {
        if (parentId == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "父分类ID不能为空");
        }
        List<ProductCategory> childCategories = productCategoryService.listChildCategories(parentId);
        return ApiResponse.success(childCategories);
    }

    /**
     * 更新商品分类状态
     */
    @PostMapping("/updateStatus/{id}")
    public ApiResponse<Boolean> updateCategoryStatus(
            @PathVariable Long id,
            @RequestParam("status") Integer status) {
        if (id == null) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类ID不能为空");
        }
        if (status == null || (status != 0 && status != 1)) {
            throw new BusinessException(ApiCode.BAD_REQUEST, "分类状态不正确");
        }
        boolean result = productCategoryService.updateCategoryStatus(id, status);
        if (!result) {
            throw new BusinessException(ApiCode.NOT_FOUND, "分类不存在或更新失败");
        }
        return ApiResponse.success(true);
    }
}