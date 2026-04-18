package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;

import com.uade.tpo.marketplace.entity.Order;



public interface OrderService {
    Order createOrderFromCart(Long userId);
    List<Order> getHistoryByUser(Long userId);
    Order getOrderById(Long orderId);
}
