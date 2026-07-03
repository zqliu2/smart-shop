package com.smartshop.service;

import com.github.pagehelper.PageInfo;
import com.smartshop.entity.Product;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService {

    List<Product> findAllWithCategory();

    Product findById(Integer id);

    Product findByIdWithCategory(Integer id);

    /**
     * 动态搜索 + 分页（阶段三）
     */
    PageInfo<Product> searchProducts(Integer catId, String keyword, Double minPrice, Double maxPrice,
                                     Integer pageNum, Integer pageSize);

    int save(Product product);

    int update(Product product);

    int deleteById(Integer id);
}
