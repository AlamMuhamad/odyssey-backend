package com.odyssey.odyssey_academy_backend.repository;

import com.odyssey.odyssey_academy_backend.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Integer> {
    List<Certification> findByStudentId(Integer studentId);
}