package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;

import com.uade.tpo.marketplace.entity.OrderItem;

public interface OrderItemService {
    List<OrderItem> getItemsByOrderId(Long orderId);
}
