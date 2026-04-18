package com.uade.tpo.marketplace.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import com.uade.tpo.marketplace.entity.Cart;
import com.uade.tpo.marketplace.entity.Order;
import com.uade.tpo.marketplace.entity.OrderItem;
import com.uade.tpo.marketplace.exceptions.BadRequestException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.exceptions.InsufficientStockException;
import com.uade.tpo.marketplace.repository.CartRepository;
import com.uade.tpo.marketplace.repository.OrderRepository;
import com.uade.tpo.marketplace.repository.VariantRepository;
import com.uade.tpo.marketplace.services.interfaces.OrderService;

import jakarta.transaction.Transactional;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired private OrderRepository orderRepository;
    @Autowired private CartRepository cartRepository;
    @Autowired private VariantRepository variantRepository;

    @Override
    @Transactional
    public Order createOrderFromCart(Long userId) {
        Cart cart = cartRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Carrito no encontrado."));

        if (cart.getCartItems().isEmpty()) {
            throw new BadRequestException("No se puede comprar un carrito vacío.");
        }

        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderDate(LocalDateTime.now());
        order.setTotal(cart.calculateTotal());

        List<OrderItem> items = cart.getCartItems().stream().map(ci -> {
            // Validación de stock final
            if (!ci.getVariant().hasStock(ci.getQuantity())) {
                throw new InsufficientStockException("Stock agotado para " + ci.getVariant().getProduct().getModel());
            }
            
            // Reducción física de stock
            ci.getVariant().reduceStock(ci.getQuantity());
            variantRepository.save(ci.getVariant());

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setVariant(ci.getVariant());
            oi.setQuantity(ci.getQuantity());
            oi.setUnitPrice(ci.getVariant().getProduct().getPrice());
            return oi;
        }).collect(Collectors.toList());

        order.setOrderItems(items);
        orderRepository.save(order);

        // Limpiar carrito
        cart.getCartItems().clear();
        cartRepository.save(cart);

        return order;
    }

    @Override
    public List<Order> getHistoryByUser(Long userId) {
        return orderRepository.findByUser_UserIdOrderByOrderDateDesc(userId);
    }

    @Override
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado."));
    }
}
