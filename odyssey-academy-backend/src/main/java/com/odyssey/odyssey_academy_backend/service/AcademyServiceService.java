package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.AcademyService;
import com.odyssey.odyssey_academy_backend.repository.AcademyServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AcademyServiceService {

    @Autowired
    private AcademyServiceRepository academyServiceRepository;

    public List<AcademyService> getAllServices() {
        return academyServiceRepository.findAll();
    }

    public AcademyService saveService(AcademyService service) {
        return academyServiceRepository.save(service);
    }
}