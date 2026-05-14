package com.odyssey.odyssey_academy_backend.repository;

import com.odyssey.odyssey_academy_backend.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    List<Course> findByIsPopularTrue();
    List<Course> findByCategoryId(Integer categoryId);
}