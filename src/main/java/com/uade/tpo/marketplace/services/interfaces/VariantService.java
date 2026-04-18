package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;
import com.uade.tpo.marketplace.entity.Variant;

public interface VariantService {
    Variant saveVariant(Variant variant);
    Variant updateStock(Long variantId, int quantity); 
    List<Variant> getVariantsByProductId(Long productId);
    Variant getVariantById(Long id); 
    void deleteVariant(Long id);
    boolean isStockAvailable(Long variantId, int quantity);
}
