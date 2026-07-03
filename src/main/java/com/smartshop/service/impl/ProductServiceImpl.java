package com.smartshop.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.smartshop.entity.Product;
import com.smartshop.mapper.ProductMapper;
import com.smartshop.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品服务实现
 *
 * 阶段三：PageHelper 分页
 * 阶段五（后续）：RedisTemplate 分布式缓存
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<Product> findAllWithCategory() {
        return productMapper.findAllWithCategory();
    }

    @Override
    @Cacheable(value = "product", key = "#id")
    public Product findById(Integer id) {
        log.info("=== [MySQL查询] 根据ID查询商品，id={} ===", id);
        return productMapper.findById(id);
    }

    @Override
    public Product findByIdWithCategory(Integer id) {
        return productMapper.findByIdWithCategory(id);
    }

    @Override
    public PageInfo<Product> searchProducts(Integer catId, String keyword, Double minPrice, Double maxPrice,
                                            Integer pageNum, Integer pageSize) {
        log.info("=== [MySQL查询] 执行商品分页查询，pageNum={}, pageSize={} ===", pageNum, pageSize);
        // 阶段三：PageHelper.startPage() 物理分页
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.searchProducts(catId, keyword, minPrice, maxPrice);
        return new PageInfo<>(list);
    }

    @Override
    public int save(Product product) {
        return productMapper.insert(product);
    }

    @Override
    @CachePut(value = "product", key = "#product.id")
    public int update(Product product) {
        return productMapper.update(product);
    }

    @Override
    @CacheEvict(value = "product", key = "#id")
    public int deleteById(Integer id) {
        return productMapper.deleteById(id);
    }
}
