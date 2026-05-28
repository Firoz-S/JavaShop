package com.ecommerce.store.controller;

import com.ecommerce.store.service.CartService;
import com.ecommerce.store.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;

    public CartController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable String productId, HttpSession session, Authentication authentication) {
        cartService.addToCart(authentication, session, productId);
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String cart(Model model, HttpSession session, Authentication authentication) {
        model.addAttribute("lines", cartService.getLines(authentication, session));
        model.addAttribute("total", cartService.total(authentication, session));
        return "cart";
    }

    @PostMapping("/cart/checkout")
    public String checkout(HttpSession session,
                           Authentication authentication,
                           @RequestParam(defaultValue = "COD") String paymentMethod) {
        var lines = cartService.getLines(authentication, session);
        orderService.placeOrder(authentication.getName(), lines, paymentMethod);
        cartService.clear(authentication, session);
        return "redirect:/cart?success&payment=" + paymentMethod;
    }
}
