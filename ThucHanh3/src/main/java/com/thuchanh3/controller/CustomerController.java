package com.thuchanh3.controller;

import com.thuchanh3.model.Customer;
import com.thuchanh3.service.CustomerService;
import com.thuchanh3.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.model.IModel;

import java.util.Optional;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    ICustomerService customerService;
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("customer", new Customer());
        return "/customers/create";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute Customer customer, Model model) {
        customerService.save(customer);
        model.addAttribute("customer", new Customer());
        model.addAttribute("message", "Customer created successfully");
        return "/customers/create";
    }
    @GetMapping
    public String show(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "/customers/list";
    }
    @GetMapping("/update/{id}")
    public String update(Model model, @PathVariable long id) {
        Optional<Customer> customer = customerService.findById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());

            return "/customers/update";
        }else {
            return "/error_404";
        }
    }
    @PostMapping("/update")
    public String update(@ModelAttribute Customer customer, Model model) {
        customerService.save(customer);
        model.addAttribute("customer", customer);
        model.addAttribute("message", "Customer updated successfully");
        return "/customers/update";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id, Model model) {
        Optional<Customer> customer = customerService.findById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());
            return "/customers/delete";
        }else{
            return "/error_404";
        }
    }
    @PostMapping("/delete")
    public String delete(@ModelAttribute Customer customer, Model model) {
        customerService.delete(customer.getId());
        return "redirect:/customers";
    }
}
