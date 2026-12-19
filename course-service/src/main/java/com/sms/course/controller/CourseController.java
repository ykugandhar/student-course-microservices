
package com.sms.course.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sms.course.dto.CourseRequestDTO;
import com.sms.course.dto.CourseResponseDTO;
import com.sms.course.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Create course
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(
            @Valid @RequestBody CourseRequestDTO requestDTO) {

        CourseResponseDTO response =
                courseService.createCourse(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all courses
    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {

        List<CourseResponseDTO> courses =
                courseService.getAllCourses();

        return ResponseEntity.ok(courses);
    }

    // Get course by ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(
            @PathVariable Long id) {

        CourseResponseDTO response =
                courseService.getCourseById(id);

        return ResponseEntity.ok(response);
    }

    // Update course
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO requestDTO) {

        CourseResponseDTO response =
                courseService.updateCourse(id, requestDTO);

        return ResponseEntity.ok(response);
    }

    // Delete course
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);

        return ResponseEntity.noContent().build();
    }
}
