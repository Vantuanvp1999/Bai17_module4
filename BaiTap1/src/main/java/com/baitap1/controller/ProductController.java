package com.baitap1.controller;

import com.baitap1.model.Product;
import com.baitap1.repository.IProductRepository;
import com.baitap1.serivce.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    IProductService productService;
    @GetMapping
    public String index(Model model) {
        model.addAttribute("products",productService.findAll());
        return "/list";
    }
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product",new Product());
        return "/create";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute Product product, Model model) {
        productService.save(product);
        model.addAttribute("product",new Product());
        model.addAttribute("message","Product created");
        return "/create";
    }
    @GetMapping("/update/{id}")
    public String update(Model model, @PathVariable long id) {
        Optional<Product> product = productService.findById(id);
        model.addAttribute("product",product.get());
        return "/update";
    }
    @PostMapping("/update")
    public String update(@ModelAttribute Product product, Model model) {
        productService.save(product);
        model.addAttribute("product",product);
        model.addAttribute("message","Product updated");
        return "/update";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id, Model model) {
        Optional<Product> product = productService.findById(id);
        model.addAttribute("product",product.get());
        return "/delete";
    }
    @PostMapping("/delete")
    public String delete(@ModelAttribute Product product, Model model) {
        productService.delete(product.getId());
        return "redirect:/products";
    }
}
