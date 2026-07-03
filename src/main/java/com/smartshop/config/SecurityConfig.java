package com.smartshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 安全配置（阶段四）
 *
 * - 自定义登录页面 Login.html
 * - 从数据库加载用户和角色
 * - URL 授权拦截：敏感操作仅 ROLE_admin 可访问
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * 密码编码器 — DelegatingPasswordEncoder 支持 {noop}、{bcrypt} 等前缀
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 授权规则
            .authorizeHttpRequests(auth -> auth
                // 静态资源和登录页允许匿名访问
                .requestMatchers("/css/**", "/img/**", "/login", "/logout").permitAll()
                // 商品添加/编辑/删除 仅管理员可访问（阶段四-3）
                .requestMatchers("/product/add", "/product/edit/**", "/product/delete/**").hasRole("admin")
                // 分类管理 仅管理员可访问
                .requestMatchers("/category/**").hasRole("admin")
                // 其他所有请求需要登录
                .anyRequest().authenticated()
            )
            // 自定义登录页面（阶段四-1）
            .formLogin(form -> form
                .loginPage("/login")              // 自定义登录页 URL
                .loginProcessingUrl("/login")     // 登录表单提交地址
                .defaultSuccessUrl("/index", true) // 登录成功后跳转到主页
                .failureUrl("/login?error=true")  // 登录失败回到登录页
                .permitAll()
            )
            // 退出登录
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            // 允许同源 iframe 嵌套（本项目基于 iframe 架构）
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            // 禁用 CSRF（为简化演示，实际项目建议开启）
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
