package com.ecommerce.store.service;

import com.ecommerce.store.model.Product;
import com.ecommerce.store.model.User;
import com.ecommerce.store.repository.ProductRepository;
import com.ecommerce.store.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartService {

    private static final String CART_KEY = "cart";
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @SuppressWarnings("unchecked")
    public Map<String, Integer> getCart(HttpSession session) {
        Object cart = session.getAttribute(CART_KEY);
        if (cart == null) {
            Map<String, Integer> newCart = new HashMap<>();
            session.setAttribute(CART_KEY, newCart);
            return newCart;
        }
        return (Map<String, Integer>) cart;
    }

    private boolean hasRealUser(Authentication authentication) {
        return authentication != null
            && authentication.isAuthenticated()
            && !"anonymousUser".equals(authentication.getName());
    }

    private User getUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName()).orElseThrow();
    }

    private Map<String, Integer> getPersistentCart(Authentication authentication, HttpSession session) {
        if (!hasRealUser(authentication)) {
            return getCart(session);
        }
        User user = getUser(authentication);
        Map<String, Integer> dbCart = user.getCartItems();
        if (dbCart == null) {
            dbCart = new HashMap<>();
        } else {
            dbCart = new HashMap<>(dbCart);
        }

        Map<String, Integer> sessionCart = getCart(session);
        if (!sessionCart.isEmpty()) {
            for (Map.Entry<String, Integer> entry : sessionCart.entrySet()) {
                dbCart.put(entry.getKey(), dbCart.getOrDefault(entry.getKey(), 0) + entry.getValue());
            }
            sessionCart.clear();
        }

        user.setCartItems(dbCart);
        userRepository.save(user);
        return dbCart;
    }

    public void addToCart(Authentication authentication, HttpSession session, String productId) {
        Map<String, Integer> cart = getPersistentCart(authentication, session);
        cart.put(productId, cart.getOrDefault(productId, 0) + 1);
        if (hasRealUser(authentication)) {
            User user = getUser(authentication);
            user.setCartItems(cart);
            userRepository.save(user);
        }
    }

    public List<CartLine> getLines(Authentication authentication, HttpSession session) {
        Map<String, Integer> cart = getPersistentCart(authentication, session);
        List<CartLine> lines = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            productRepository.findById(entry.getKey()).ifPresent(product ->
                lines.add(new CartLine(product, entry.getValue()))
            );
        }
        return lines;
    }

    public BigDecimal total(Authentication authentication, HttpSession session) {
        return getLines(authentication, session).stream()
            .map(CartLine::lineTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void clear(Authentication authentication, HttpSession session) {
        if (hasRealUser(authentication)) {
            User user = getUser(authentication);
            user.setCartItems(new HashMap<>());
            userRepository.save(user);
        }
        getCart(session).clear();
    }

    public record CartLine(Product product, int quantity) {
        public BigDecimal lineTotal() {
            return product.getPrice().multiply(BigDecimal.valueOf(quantity));
        }
    }
}
