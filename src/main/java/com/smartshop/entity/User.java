package com.smartshop.entity;

import lombok.Data;

/**
 * 用户实体 — 对应 t_user 表
 */
@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private Integer active;     // 1=可用, 0=不可用
}
