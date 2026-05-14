package com.odyssey.odyssey_academy_backend.controller;

import com.odyssey.odyssey_academy_backend.entity.Gallery;
import com.odyssey.odyssey_academy_backend.service.GalleryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@CrossOrigin(origins = "*")
public class GalleryController {

    @Autowired
    private GalleryService galleryService;

    @GetMapping
    public ResponseEntity<List<Gallery>> getAllGallery() {
        return ResponseEntity.ok(galleryService.getAllGallery());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Gallery>> getGalleryByCategory(@PathVariable String category) {
        return ResponseEntity.ok(galleryService.getGalleryByCategory(category));
    }

    @PostMapping
    public ResponseEntity<Gallery> addImage(@RequestBody Gallery gallery) {
        return ResponseEntity.status(HttpStatus.CREATED).body(galleryService.saveGallery(gallery));
    }
}