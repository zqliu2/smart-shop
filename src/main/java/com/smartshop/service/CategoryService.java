package com.smartshop.service;

import com.smartshop.entity.Category;

import java.util.List;

/**
 * 分类服务接口
 */
public interface CategoryService {

    List<Category> findAll();

    Category findById(Integer id);

    int save(Category category);

    int update(Category category);

    int deleteById(Integer id);
}
