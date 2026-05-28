package com.ecommerce.store.service;

import com.ecommerce.store.model.Order;
import com.ecommerce.store.repository.UserRepository;
import com.ecommerce.store.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public void placeOrder(String userEmail, List<CartService.CartLine> lines, String paymentMethod) {
        if (lines.isEmpty()) {
            return;
        }

        Order order = new Order();
        order.setUserEmail(userEmail);
        order.setCreatedAt(Instant.now());

        List<Order.OrderItem> items = lines.stream().map(line -> {
            Order.OrderItem item = new Order.OrderItem();
            item.setProductId(line.product().getId());
            item.setName(line.product().getName());
            item.setImageUrl(line.product().getImageUrl());
            item.setPrice(line.product().getPrice());
            item.setQuantity(line.quantity());
            item.setLineTotal(line.lineTotal());
            return item;
        }).toList();

        order.setItems(items);
        order.setTotal(items.stream().map(Order.OrderItem::getLineTotal).reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add));
        String normalizedPayment = paymentMethod == null ? "COD" : paymentMethod.trim().toUpperCase(Locale.ROOT);
        if (!"ONLINE".equals(normalizedPayment)) {
            normalizedPayment = "COD";
        }
        order.setPaymentMethod(normalizedPayment);
        if ("ONLINE".equals(normalizedPayment)) {
            order.setPaymentStatus("PAID");
            order.setPaymentReference("MOCKPAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(Locale.ROOT));
        } else {
            order.setPaymentStatus("PAY_ON_DELIVERY");
            order.setPaymentReference("COD");
        }
        Order savedOrder = orderRepository.save(order);
        userRepository.findByEmail(userEmail).ifPresent(user -> {
            List<String> orderIds = user.getOrderIds();
            if (orderIds == null) {
                orderIds = new ArrayList<>();
            }
            orderIds.add(savedOrder.getId());
            user.setOrderIds(orderIds);
            userRepository.save(user);
        });
    }

    public List<Order> getOrdersForUser(String userEmail) {
        return orderRepository.findByUserEmailOrderByCreatedAtDesc(userEmail);
    }
}
