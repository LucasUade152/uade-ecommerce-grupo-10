package com.uade.tpo.marketplace.services.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Cart;
import com.uade.tpo.marketplace.entity.CartItem;
import com.uade.tpo.marketplace.entity.Variant;
import com.uade.tpo.marketplace.exceptions.InsufficientStockException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.repository.CartItemRepository;
import com.uade.tpo.marketplace.repository.CartRepository;
import com.uade.tpo.marketplace.repository.VariantRepository;
import com.uade.tpo.marketplace.services.interfaces.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService {
    @Autowired private CartItemRepository cartItemRepository;
    @Autowired private CartRepository cartRepository;
    @Autowired private VariantRepository variantRepository;

    @Override
    public void addVariantToCart(Long userId, Long variantId, int quantity) {
        Cart cart = cartRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Carrito no encontrado."));
        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResourceNotFoundException("Talle no encontrado."));

        if (!variant.hasStock(quantity)) {
            throw new InsufficientStockException("Stock insuficiente para el talle " + variant.getSize());
        }

        // Si ya existe el item en el carrito, actualizamos cantidad, si no, creamos uno nuevo
        CartItem item = cart.getCartItems().stream()
                .filter(i -> i.getVariant().getVariantId().equals(variantId))
                .findFirst().orElse(new CartItem());

        item.setCart(cart);
        item.setVariant(variant);
        item.setQuantity(item.getQuantity() + quantity);
        
        cartItemRepository.save(item);
    }

    @Override
    public void removeItemFromCart(Long cartItemId) {
        if (!cartItemRepository.existsById(cartItemId)) {
            throw new ResourceNotFoundException("El ítem no existe en el carrito.");
        }
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    public void updateQuantity(Long cartItemId, int quantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Ítem no encontrado."));
        
        if (!item.getVariant().hasStock(quantity)) {
            throw new InsufficientStockException("No puedes aumentar a esa cantidad, no hay stock.");
        }
        item.setQuantity(quantity);
        cartItemRepository.save(item);
    }
}
