package com.odyssey.odyssey_academy_backend.controller;

import com.odyssey.odyssey_academy_backend.entity.AboutUs;
import com.odyssey.odyssey_academy_backend.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/about")
@CrossOrigin(origins = "*")
public class AboutController {

    @Autowired
    private AboutService aboutService;

    @GetMapping
    public ResponseEntity<AboutUs> getAboutUs() {
        return ResponseEntity.ok(aboutService.getAboutUs());
    }

    @PutMapping
    public ResponseEntity<AboutUs> updateAboutUs(@RequestBody AboutUs aboutUs) {
        return ResponseEntity.ok(aboutService.saveAboutUs(aboutUs));
    }
}