package com.odyssey.odyssey_academy_backend.controller;

import com.odyssey.odyssey_academy_backend.entity.AcademyStats;
import com.odyssey.odyssey_academy_backend.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "*")
public class StatsController {

    @Autowired
    private StatsService statsService;

    @GetMapping
    public ResponseEntity<AcademyStats> getStats() {
        return ResponseEntity.ok(statsService.getStats());
    }

    @PutMapping
    public ResponseEntity<AcademyStats> updateStats(@RequestBody AcademyStats stats) {
        return ResponseEntity.ok(statsService.saveStats(stats));
    }
}