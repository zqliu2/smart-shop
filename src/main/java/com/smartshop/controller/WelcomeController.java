package com.smartshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 欢迎页 Controller
 */
@Controller
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome";
    }
}
