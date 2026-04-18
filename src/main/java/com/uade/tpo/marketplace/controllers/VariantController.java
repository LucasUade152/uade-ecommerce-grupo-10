package com.uade.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uade.tpo.marketplace.entity.Variant;
import com.uade.tpo.marketplace.services.interfaces.VariantService;

@RestController
@RequestMapping("/api/variants")
public class VariantController {

    @Autowired
    private VariantService variantService;

    // Obtener todos los talles de un producto específico
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Variant>> getVariantsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(variantService.getVariantsByProductId(productId));
    }

    // Cargar un nuevo talle y stock para un producto
    @PostMapping
    public ResponseEntity<Variant> createVariant(@RequestBody Variant variant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(variantService.saveVariant(variant));
    }

    // Actualizar el stock de un talle específico
    // PUT /api/variants/5/stock?quantity=20
    @PutMapping("/{id}/stock")
    public ResponseEntity<Variant> updateStock(@PathVariable Long id, @RequestParam int quantity) {
        return ResponseEntity.ok(variantService.updateStock(id, quantity));
    }

    // Eliminar un talle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVariant(@PathVariable Long id) {
        variantService.deleteVariant(id);
        return ResponseEntity.noContent().build();
    }
}
