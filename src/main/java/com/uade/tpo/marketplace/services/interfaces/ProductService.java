package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;

import com.uade.tpo.marketplace.entity.Product;

public interface ProductService {
    List<Product> getAllProducts();

    Product getProductById(Long id);

    List<Product> getProductsByBrand(Long brandId);

    List<Product> getProductsByCategory(Long categoryId);

    List<Product> getProductsByGender(String gender);

    Product saveProduct(Product product);

    void deleteProduct(Long id);

    void updatePrice(Long productId, double newPrice);

    void updateStock(Long variantId, int newStock);
}
