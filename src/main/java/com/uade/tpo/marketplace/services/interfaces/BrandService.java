package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;
import com.uade.tpo.marketplace.entity.Brand;

public interface BrandService {
    List<Brand> getAllBrands();
    Brand getBrandById(Long id);
    Brand saveBrand(Brand brand);
    void deleteBrand(Long id);
}
