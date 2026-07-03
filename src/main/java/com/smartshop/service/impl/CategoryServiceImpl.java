package com.smartshop.service.impl;

import com.smartshop.entity.Category;
import com.smartshop.mapper.CategoryMapper;
import com.smartshop.service.CategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 分类服务实现
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    private static final Logger log = LoggerFactory.getLogger(CategoryServiceImpl.class);

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> findAll() {
        log.info("=== [MySQL查询] 从数据库查询分类列表 ===");
        return categoryMapper.findAll();
    }

    @Override
    @Cacheable(value = "category", key = "#id")
    public Category findById(Integer id) {
        log.info("=== [MySQL查询] 根据ID查询分类，id={} ===", id);
        return categoryMapper.findById(id);
    }

    @Override
    public int save(Category category) {
        return categoryMapper.insert(category);
    }

    @Override
    @CacheEvict(value = "category", key = "#category.id")
    public int update(Category category) {
        return categoryMapper.update(category);
    }

    @Override
    @CacheEvict(value = "category", key = "#id")
    public int deleteById(Integer id) {
        return categoryMapper.deleteById(id);
    }
}
