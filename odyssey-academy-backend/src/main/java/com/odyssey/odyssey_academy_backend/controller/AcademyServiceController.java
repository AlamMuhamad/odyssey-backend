package com.odyssey.odyssey_academy_backend.controller;

import com.odyssey.odyssey_academy_backend.entity.AcademyService;
import com.odyssey.odyssey_academy_backend.service.AcademyServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*")
public class AcademyServiceController {

    @Autowired
    private AcademyServiceService academyServiceService;

    @GetMapping
    public ResponseEntity<List<AcademyService>> getAllServices() {
        return ResponseEntity.ok(academyServiceService.getAllServices());
    }

    @PostMapping
    public ResponseEntity<AcademyService> createService(@RequestBody AcademyService service) {
        return ResponseEntity.status(HttpStatus.CREATED).body(academyServiceService.saveService(service));
    }
}