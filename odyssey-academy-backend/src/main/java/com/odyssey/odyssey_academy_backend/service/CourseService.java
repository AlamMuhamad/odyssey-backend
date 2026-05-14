package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.Course;
import com.odyssey.odyssey_academy_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Integer id) {
        return courseRepository.findById(id);
    }

    public List<Course> getPopularCourses() {
        return courseRepository.findByIsPopularTrue();
    }

    public List<Course> getCoursesByCategory(Integer categoryId) {
        return courseRepository.findByCategoryId(categoryId);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }
}