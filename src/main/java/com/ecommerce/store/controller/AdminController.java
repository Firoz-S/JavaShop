package com.ecommerce.store.controller;

import com.ecommerce.store.model.Product;
import com.ecommerce.store.repository.CategoryRepository;
import com.ecommerce.store.repository.ProductRepository;
import com.ecommerce.store.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.math.BigDecimal;

@Controller
public class AdminController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserService userService;

    public AdminController(ProductRepository productRepository, CategoryRepository categoryRepository, UserService userService) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.userService = userService;
    }

    @GetMapping("/admin")
    public String adminHome(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("users", userService.findAllUsers());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("productForm", new ProductForm());
        return "admin";
    }

    @PostMapping("/admin/products")
    public String addProduct(@Valid @ModelAttribute("productForm") ProductForm form, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return loadAdminWithErrors(model);
        }
        var category = categoryRepository.findById(form.getCategoryId()).orElseThrow();
        Product product = new Product(
            form.getName(),
            form.getDescription(),
            form.getPrice(),
            form.getImageUrl(),
            form.getBrand(),
            form.getDetails(),
            form.getStock(),
            category.getId(),
            category.getName()
        );
        productRepository.save(product);
        return "redirect:/admin";
    }

    @PostMapping("/admin/products/{id}/delete")
    public String deleteProduct(@PathVariable String id) {
        productRepository.deleteById(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/products/{id}/edit")
    public String editProduct(@PathVariable String id, @Valid @ModelAttribute("productForm") ProductForm form,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            return loadAdminWithErrors(model);
        }
        Product product = productRepository.findById(id).orElseThrow();
        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setPrice(form.getPrice());
        product.setImageUrl(form.getImageUrl());
        product.setBrand(form.getBrand());
        product.setDetails(form.getDetails());
        product.setStock(form.getStock());
        var category = categoryRepository.findById(form.getCategoryId()).orElseThrow();
        product.setCategoryId(category.getId());
        product.setCategoryName(category.getName());
        productRepository.save(product);
        return "redirect:/admin";
    }

    @GetMapping("/admin/products/{id}")
    public String editProductPage(@PathVariable String id, Model model) {
        Product product = productRepository.findById(id).orElseThrow();
        ProductForm form = new ProductForm();
        form.setName(product.getName());
        form.setDescription(product.getDescription());
        form.setPrice(product.getPrice());
        form.setImageUrl(product.getImageUrl());
        form.setBrand(product.getBrand());
        form.setDetails(product.getDetails());
        form.setStock(product.getStock());
        form.setCategoryId(product.getCategoryId());
        model.addAttribute("editProductId", id);
        model.addAttribute("productForm", form);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("users", userService.findAllUsers());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin";
    }

    private String loadAdminWithErrors(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("users", userService.findAllUsers());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin";
    }

    public static class ProductForm {
        @NotBlank
        private String name;
        @NotBlank
        private String description;
        @NotNull
        @DecimalMin("0.1")
        private BigDecimal price;
        @NotBlank
        private String imageUrl;
        @NotBlank
        private String brand;
        @NotBlank
        private String details;
        @NotNull
        @Min(0)
        private Integer stock;
        @NotNull
        private String categoryId;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public String getBrand() {
            return brand;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }

        public String getDetails() {
            return details;
        }

        public void setDetails(String details) {
            this.details = details;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public String getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }
    }
}
