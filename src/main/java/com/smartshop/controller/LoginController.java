package com.smartshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 登录 & 主页 Controller
 */
@Controller
public class LoginController {

    /**
     * 自定义登录页（阶段四-1）
     */
    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "用户名或密码错误！");
        }
        if (logout != null) {
            model.addAttribute("msg", "您已成功退出登录。");
        }
        return "Login";
    }

    /**
     * 主框架页 — iframe 外壳
     */
    @GetMapping("/index")
    public String index() {
        return "Index";
    }

    /**
     * 默认首页跳转
     */
    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }
}
