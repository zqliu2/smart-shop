package com.smartshop.controller;

import com.github.pagehelper.PageInfo;
import com.smartshop.entity.Category;
import com.smartshop.entity.Product;
import com.smartshop.service.CategoryService;
import com.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 商品 Controller — 处理商品 CRUD、搜索、分页
 */
@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    /**
     * 商品列表（含搜索 + 分页）— 阶段二 & 阶段三
     */
    @GetMapping("/list")
    public String list(@RequestParam(value = "catId", required = false) Integer catId,
                       @RequestParam(value = "keyword", required = false) String keyword,
                       @RequestParam(value = "minPrice", required = false) Double minPrice,
                       @RequestParam(value = "maxPrice", required = false) Double maxPrice,
                       @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
                       @RequestParam(value = "pageSize", defaultValue = "5") Integer pageSize,
                       Model model) {

        // 动态搜索 + 分页
        PageInfo<Product> pageInfo = productService.searchProducts(catId, keyword, minPrice, maxPrice, pageNum, pageSize);
        List<Category> categories = categoryService.findAll();

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("categories", categories);
        // 保留查询条件用于回显和翻页
        model.addAttribute("catId", catId);
        model.addAttribute("keyword", keyword);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        return "product/list";
    }

    /**
     * 商品添加页面 — 仅 admin
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("product", new Product());
        return "product/add";
    }

    /**
     * 商品添加提交 — 仅 admin
     */
    @PostMapping("/add")
    public String addSubmit(Product product, RedirectAttributes ra) {
        productService.save(product);
        ra.addFlashAttribute("msg", "商品添加成功！");
        return "redirect:/product/list";
    }

    /**
     * 商品编辑页面 — 仅 admin
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Product product = productService.findByIdWithCategory(id);
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        return "product/edit";
    }

    /**
     * 商品编辑提交 — 仅 admin
     */
    @PostMapping("/edit")
    public String editSubmit(Product product, RedirectAttributes ra) {
        productService.update(product);
        ra.addFlashAttribute("msg", "商品更新成功！");
        return "redirect:/product/list";
    }

    /**
     * 商品删除 — 仅 admin
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        productService.deleteById(id);
        ra.addFlashAttribute("msg", "商品删除成功！");
        return "redirect:/product/list";
    }
}
