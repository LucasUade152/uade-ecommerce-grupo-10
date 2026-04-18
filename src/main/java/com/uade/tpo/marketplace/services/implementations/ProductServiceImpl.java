package com.uade.tpo.marketplace.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Product;
import com.uade.tpo.marketplace.entity.Variant;
import com.uade.tpo.marketplace.exceptions.BadRequestException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.repository.ProductRepository;
import com.uade.tpo.marketplace.repository.VariantRepository;
import com.uade.tpo.marketplace.services.interfaces.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VariantRepository variantRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
    }

    @Override
    public Product saveProduct(Product product) {
        if (product.getPrice() <= 0) {
            throw new BadRequestException("El precio de la zapatilla debe ser mayor a 0.");
        }
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar un producto inexistente.");
        }
        productRepository.deleteById(id);
    }

    @Override
    public void updatePrice(Long productId, double newPrice) {
        if (newPrice <= 0) {
            throw new BadRequestException("El nuevo precio debe ser positivo.");
        }
        Product product = getProductById(productId);
        product.setPrice(newPrice);
        productRepository.save(product);
    }

    @Override
    public List<Product> getProductsByBrand(Long brandId) {
        return productRepository.findByBrand_BrandId(brandId);
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategory_CategoryId(categoryId);
    }

    @Override
    public List<Product> getProductsByGender(String gender) {
        return productRepository.findByGender(gender);
    }

    @Override
    public void updateStock(Long variantId, int newStock) {
        if (newStock < 0) {
            throw new BadRequestException("El stock no puede ser negativo.");
        }
        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResourceNotFoundException("Talle no encontrado."));
        variant.setStock(newStock);
        variantRepository.save(variant);
    }
}
