package com.odyssey.odyssey_academy_backend.repository;

import com.odyssey.odyssey_academy_backend.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Integer> {
    List<Trainer> findByIsActiveTrue();
}