package com.uade.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Variant;

@Repository
public interface VariantRepository extends JpaRepository<Variant, Long> {
    // Obtener todos los talles de una zapatilla especifica
    List<Variant> findByProduct_ProductId(Long productId);
}
