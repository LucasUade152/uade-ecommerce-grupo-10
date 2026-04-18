package com.uade.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uade.tpo.marketplace.entity.Order;
import com.uade.tpo.marketplace.services.interfaces.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // ¡FINALIZAR COMPRA! Toma el carrito del usuario y crea la orden
    // POST /api/orders/user/1/checkout
    @PostMapping("/user/{userId}/checkout")
    public ResponseEntity<Order> checkout(@PathVariable Long userId) {
        Order newOrder = orderService.createOrderFromCart(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }

    // Ver el historial de compras de un usuario
    // GET /api/orders/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrderHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getHistoryByUser(userId));
    }

    // Ver el detalle de una orden específica (factura)
    // GET /api/orders/10
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }
}
