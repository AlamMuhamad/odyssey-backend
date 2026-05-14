package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.AboutUs;
import com.odyssey.odyssey_academy_backend.repository.AboutUsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AboutService {

    @Autowired
    private AboutUsRepository aboutUsRepository;

    public AboutUs getAboutUs() {
        return aboutUsRepository.findById(1).orElse(null);
    }

    public AboutUs saveAboutUs(AboutUs aboutUs) {
        aboutUs.setId(1);
        return aboutUsRepository.save(aboutUs);
    }
}