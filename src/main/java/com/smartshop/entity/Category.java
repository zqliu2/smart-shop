package com.smartshop.entity;

import lombok.Data;

/**
 * 商品分类实体 — 对应 category 表
 */
@Data
public class Category {
    private Integer id;
    private String name;
    private String descp;       // 分类描述
}
