package com.smartshop.controller;

import com.smartshop.entity.Category;
import com.smartshop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 分类管理 Controller — 仅 admin 可访问
 */
@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 分类列表
     */
    @GetMapping("/list")
    public String list(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        return "category/list";
    }

    /**
     * 添加分类
     */
    @PostMapping("/add")
    public String add(Category category, RedirectAttributes ra) {
        categoryService.save(category);
        ra.addFlashAttribute("msg", "分类添加成功！");
        return "redirect:/category/list";
    }

    /**
     * 删除分类
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        categoryService.deleteById(id);
        ra.addFlashAttribute("msg", "分类删除成功！");
        return "redirect:/category/list";
    }
}
