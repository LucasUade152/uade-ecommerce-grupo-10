package com.uade.tpo.marketplace.services.implementations;

import java.util.Optional; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Cart;
import com.uade.tpo.marketplace.entity.CartItem;
import com.uade.tpo.marketplace.entity.User;
import com.uade.tpo.marketplace.entity.Variant;
import com.uade.tpo.marketplace.exceptions.InsufficientStockException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.exceptions.UnauthorizedActionException;

import com.uade.tpo.marketplace.repository.CartRepository;
import com.uade.tpo.marketplace.repository.CartItemRepository; 
import com.uade.tpo.marketplace.repository.UserRepository;
import com.uade.tpo.marketplace.repository.VariantRepository;

import com.uade.tpo.marketplace.services.interfaces.CartService;

@Service
public class CartServiceImpl implements CartService {
    
    @Autowired 
    private CartRepository cartRepository;

    @Autowired 
    private VariantRepository variantRepository;
    
    @Autowired 
    private CartItemRepository cartItemRepository;

    // AGREGAMOS EL REPOSITORIO DE USUARIOS
    @Autowired
    private UserRepository userRepository;

    @Override
    public Cart getCartByUserId(Long userId) {
        // Usamos orElseGet: Si lo encuentra lo devuelve. Si no, ejecuta el código de adentro para crearlo.
        return cartRepository.findByUser_UserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("No se encontró al usuario con ID: " + userId));
                    
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = getCartByUserId(userId);
        
        if (cart.getCartItems() != null && !cart.getCartItems().isEmpty()) {
            cartItemRepository.deleteAll(cart.getCartItems());
            cart.getCartItems().clear();
        }
        
        cartRepository.save(cart);
    }

    @Override
    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }

    @Override
    public void addProductToCart(Long userId, Long variantId, int quantity) {
        // Ahora este método es invencible: o te trae el carrito o te crea uno nuevo.
        Cart cart = getCartByUserId(userId);
        
        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResourceNotFoundException("Talle no encontrado con ID: " + variantId));

        if (!variant.hasStock(quantity)) {
            throw new InsufficientStockException("Stock insuficiente para el talle " + variant.getSize());
        }

        Optional<CartItem> existingItem = cart.getCartItems() != null ? 
                cart.getCartItems().stream()
                .filter(item -> item.getVariant().getVariantId().equals(variantId))
                .findFirst() : Optional.empty();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setVariant(variant);
            newItem.setQuantity(quantity);
            cartItemRepository.save(newItem);
        }
    }

    @Override
    public void removeProductFromCart(Long userId, Long cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("El ítem no existe en el carrito."));
        
        if (!item.getCart().getUser().getUserId().equals(userId)) {
            throw new UnauthorizedActionException("No tienes permiso para eliminar este ítem.");
        }

        cartItemRepository.delete(item);
    }
}