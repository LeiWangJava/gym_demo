package com.example.gym.repository;

import com.example.gym.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author clown
 * @Date 1/11/2026  12:31 PM
 * @Version 1.0
 */
public interface CourseRepository extends JpaRepository<Course, Long> {
}
