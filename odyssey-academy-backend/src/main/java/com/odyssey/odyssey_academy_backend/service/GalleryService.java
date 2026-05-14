package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.Gallery;
import com.odyssey.odyssey_academy_backend.repository.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GalleryService {

    @Autowired
    private GalleryRepository galleryRepository;

    public List<Gallery> getAllGallery() {
        return galleryRepository.findAll();
    }

    public List<Gallery> getGalleryByCategory(String category) {
        return galleryRepository.findByCategory(category);
    }

    public Gallery saveGallery(Gallery gallery) {
        return galleryRepository.save(gallery);
    }
}