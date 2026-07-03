package com.smartshop.entity;

import lombok.Data;

import java.time.LocalDate;

/**
 * 商品实体 — 对应 product 表
 */
@Data
public class Product {
    private Integer id;
    private String name;
    private String photoUrl;        // 商品图片URL (map-underscore-to-camel-case: photo_url → photoUrl)
    private Double price;
    private String descp;           // 商品描述
    private LocalDate releaseDate;  // 发布日期 (map-underscore-to-camel-case: release_date → releaseDate)
    private Integer catId;          // 分类ID (map-underscore-to-camel-case: cat_id → catId)

    // 以下字段仅用于多表联查时接收分类名称，非数据库字段
    private String catName;         // 分类名称 (联查 category.name AS cat_name)
}
