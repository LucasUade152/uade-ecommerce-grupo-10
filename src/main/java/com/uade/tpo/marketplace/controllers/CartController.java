package com.uade.tpo.marketplace.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uade.tpo.marketplace.entity.Cart;
import com.uade.tpo.marketplace.services.interfaces.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    // Ver el carrito de un usuario
    // GET /api/carts/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<Cart> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    // Agregar un producto (talle) al carrito
    // POST /api/carts/user/1/add?variantId=5&quantity=2
    @PostMapping("/user/{userId}/add")
    public ResponseEntity<Void> addProductToCart(
            @PathVariable Long userId,
            @RequestParam Long variantId,
            @RequestParam int quantity) {
        
        cartService.addProductToCart(userId, variantId, quantity);
        return ResponseEntity.ok().build();
    }

    // Quitar un ítem específico del carrito
    // DELETE /api/carts/user/1/remove/15
    @DeleteMapping("/user/{userId}/remove/{cartItemId}")
    public ResponseEntity<Void> removeProductFromCart(
            @PathVariable Long userId,
            @PathVariable Long cartItemId) {
        
        cartService.removeProductFromCart(userId, cartItemId);
        return ResponseEntity.noContent().build();
    }

    // Vaciar todo el carrito
    // DELETE /api/carts/user/1/clear
    @DeleteMapping("/user/{userId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
