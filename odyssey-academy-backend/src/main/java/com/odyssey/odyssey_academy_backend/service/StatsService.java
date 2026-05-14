package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.AcademyStats;
import com.odyssey.odyssey_academy_backend.repository.AcademyStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    @Autowired
    private AcademyStatsRepository academyStatsRepository;

    public AcademyStats getStats() {
        return academyStatsRepository.findById(1).orElse(null);
    }

    public AcademyStats saveStats(AcademyStats stats) {
        stats.setId(1);
        return academyStatsRepository.save(stats);
    }
}