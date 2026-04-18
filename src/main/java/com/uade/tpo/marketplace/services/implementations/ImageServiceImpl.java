package com.uade.tpo.marketplace.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Image;
import com.uade.tpo.marketplace.exceptions.BadRequestException;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.repository.ImageRepository;
import com.uade.tpo.marketplace.services.interfaces.ImageService;

@Service
public class ImageServiceImpl implements ImageService {
    @Autowired private ImageRepository imageRepository;

    @Override
    public List<Image> getImagesByProductId(Long productId) {
        return imageRepository.findAll().stream()
                .filter(img -> img.getProduct().getProductId().equals(productId))
                .toList();
    }

    @Override
    public Image saveImage(Image image) {
        if (image.getUrl() == null || image.getUrl().isEmpty()) {
            throw new BadRequestException("La URL de la imagen es obligatoria.");
        }
        return imageRepository.save(image);
    }

    @Override
    public void deleteImage(Long id) {
        if (!imageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Imagen no encontrada.");
        }
        imageRepository.deleteById(id);
    }
}
