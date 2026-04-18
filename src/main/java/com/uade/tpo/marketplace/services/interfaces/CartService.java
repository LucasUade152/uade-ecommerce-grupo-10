package com.uade.tpo.marketplace.services.interfaces;

import com.uade.tpo.marketplace.entity.Cart;

public interface CartService {
    Cart getCartByUserId(Long userId);
    void addProductToCart(Long userId, Long variantId, int quantity);
    void removeProductFromCart(Long userId, Long cartItemId);
    void clearCart(Long userId);
    Cart saveCart(Cart cart);
}
