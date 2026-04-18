package com.uade.tpo.marketplace.services.interfaces;

public interface CartItemService {
    void addVariantToCart(Long userId, Long variantId, int quantity);

    void removeItemFromCart(Long cartItemId);

    void updateQuantity(Long cartItemId, int quantity);
}
