package com.uade.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Buscar zapatillas por marca
    List<Product> findByBrand_BrandName(String brandName);

    // Buscar por categoria
    List<Product> findByCategory_CategoryName(String categoryName);

    // Buscar por genero
    List<Product> findByGender(String gender);

    List<Product> findByBrand_BrandId(Long brandId);

    List<Product> findByCategory_CategoryId(Long categoryId);
}
