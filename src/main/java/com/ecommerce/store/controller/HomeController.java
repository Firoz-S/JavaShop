package com.ecommerce.store.controller;

import com.ecommerce.store.repository.CategoryRepository;
import com.ecommerce.store.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class HomeController {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public HomeController(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        if (q != null && !q.isBlank()) {
            model.addAttribute("products", productRepository.search(q.trim()));
            model.addAttribute("searchQuery", q.trim());
        } else {
            model.addAttribute("products", productRepository.findAll());
        }
        return "home";
    }

    @GetMapping("/products/category/{categoryId}")
    public String byCategory(@PathVariable String categoryId, Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("products", productRepository.findByCategoryId(categoryId));
        model.addAttribute("selectedCategoryId", categoryId);
        return "home";
    }

    @GetMapping("/products/{productId}")
    public String productDetails(@PathVariable String productId, Model model) {
        var product = productRepository.findById(productId).orElseThrow();
        model.addAttribute("product", product);
        model.addAttribute("similarProducts",
            productRepository.findTop8ByCategoryIdAndIdNot(product.getCategoryId(), productId));
        model.addAttribute("categories", categoryRepository.findAll());
        return "product-details";
    }

    @GetMapping("/api/search/suggest")
    @ResponseBody
    public List<String> suggest(@RequestParam("q") String q) {
        if (q == null || q.isBlank()) {
            return List.of();
        }
        return productRepository.search(q.trim()).stream()
            .map(p -> p.getName())
            .distinct()
            .limit(6)
            .toList();
    }
}
