package com.sms.course.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.course.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCourseCodeIgnoreCase(String courseCode);
}
