
package com.sms.enrollment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sms.enrollment.dto.EnrollmentRequestDTO;
import com.sms.enrollment.dto.EnrollmentResponseDTO;
import com.sms.enrollment.service.EnrollmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // Create Enrollment
    @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(
            @Valid @RequestBody EnrollmentRequestDTO dto) {

        EnrollmentResponseDTO response =
                enrollmentService.createEnrollment(dto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Enrollments
    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments() {

        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    // Get Enrollment By ID
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
    }

    // Update Enrollment
    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> updateEnrollment(
            @PathVariable Long id,
            @Valid @RequestBody EnrollmentRequestDTO dto) {

        return ResponseEntity.ok(
                enrollmentService.updateEnrollment(id, dto));
    }

    // Delete Enrollment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(
            @PathVariable Long id) {

        enrollmentService.deleteEnrollment(id);

        return ResponseEntity.ok("Enrollment deleted successfully");
    }

    // Get Enrollments By Student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentResponseDTO>>
            getEnrollmentsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByStudentId(studentId));
    }

    // Get Enrollments By Course ID
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<EnrollmentResponseDTO>>
            getEnrollmentsByCourseId(@PathVariable Long courseId) {
        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByCourseId(courseId));
    }
}
