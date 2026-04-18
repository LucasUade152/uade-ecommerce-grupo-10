package com.uade.tpo.marketplace.services.implementations;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Variant;
import com.uade.tpo.marketplace.exceptions.BadRequestException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.repository.VariantRepository;
import com.uade.tpo.marketplace.services.interfaces.VariantService;

@Service
public class VariantServiceImpl implements VariantService {
    
    @Autowired 
    private VariantRepository variantRepository;

    @Override
    public List<Variant> getVariantsByProductId(Long productId) {
        return variantRepository.findByProduct_ProductId(productId);
    }

    @Override
    public Variant getVariantById(Long id) {
        return variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El talle especificado no existe."));
    }

    @Override
    public Variant saveVariant(Variant variant) {
        if (variant.getStock() < 0) {
            throw new BadRequestException("El stock inicial no puede ser negativo.");
        }
        return variantRepository.save(variant);
    }

    @Override
    public void deleteVariant(Long id) {
        if (!variantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Talle no encontrado para eliminar.");
        }
        variantRepository.deleteById(id);
    }

    @Override
    public Variant updateStock(Long variantId, int quantity) {
        if (quantity < 0) {
            throw new BadRequestException("La cantidad de stock no puede ser negativa.");
        }
        Variant variant = getVariantById(variantId);
        variant.setStock(quantity);
        return variantRepository.save(variant); 
    }

    @Override
    public boolean isStockAvailable(Long variantId, int quantity) {
        Variant variant = getVariantById(variantId);
        return variant.hasStock(quantity); 
    }
}