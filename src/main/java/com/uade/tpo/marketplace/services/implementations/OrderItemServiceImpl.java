package com.uade.tpo.marketplace.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.OrderItem;
import com.uade.tpo.marketplace.repository.OrderItemRepository;
import com.uade.tpo.marketplace.services.interfaces.OrderItemService;

@Service
public class OrderItemServiceImpl implements OrderItemService {
    @Autowired private OrderItemRepository orderItemRepository;

    @Override
    public List<OrderItem> getItemsByOrderId(Long orderId) {
        // Filtramos los items que pertenecen a esa orden
        return orderItemRepository.findAll().stream()
                .filter(item -> item.getOrder().getOrderId().equals(orderId))
                .toList();
    }
}
