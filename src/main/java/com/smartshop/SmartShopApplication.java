package com.smartshop;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 智慧商品信息管理系统 - 主启动类
 *
 * @EnableCaching 开启 Spring 声明式缓存
 */
@SpringBootApplication
@MapperScan("com.smartshop.mapper")
@EnableCaching
public class SmartShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartShopApplication.class, args);
        System.out.println("========================================");
        System.out.println("  智慧商品信息管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("========================================");
    }
}
