package com.odyssey.odyssey_academy_backend.repository;

import com.odyssey.odyssey_academy_backend.entity.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Integer> {
    List<Gallery> findByCategory(String category);
}