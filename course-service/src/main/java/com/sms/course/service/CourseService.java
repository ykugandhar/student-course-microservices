
package com.sms.course.service;

import java.util.List;

import com.sms.course.dto.CourseRequestDTO;
import com.sms.course.dto.CourseResponseDTO;

public interface CourseService {

    CourseResponseDTO createCourse(CourseRequestDTO requestDTO);

    List<CourseResponseDTO> getAllCourses();

    CourseResponseDTO getCourseById(Long id);

    CourseResponseDTO updateCourse(Long id, CourseRequestDTO requestDTO);

    void deleteCourse(Long id);
}
