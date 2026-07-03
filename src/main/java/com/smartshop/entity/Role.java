package com.smartshop.entity;

import lombok.Data;

/**
 * 角色实体 — 对应 t_role 表
 */
@Data
public class Role {
    private Integer id;
    private String role;        // ROLE_admin, ROLE_normal
}
