package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;

import com.uade.tpo.marketplace.entity.Image;

public interface ImageService {
    Image saveImage(Image image);

    List<Image> getImagesByProductId(Long productId);

    void deleteImage(Long id);
}
