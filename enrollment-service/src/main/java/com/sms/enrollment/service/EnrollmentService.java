package com.sms.enrollment.service;

import java.util.List;

import com.sms.enrollment.dto.EnrollmentRequestDTO;
import com.sms.enrollment.dto.EnrollmentResponseDTO;

public interface EnrollmentService {

    EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO dto);

    List<EnrollmentResponseDTO> getAllEnrollments();

    EnrollmentResponseDTO getEnrollmentById(Long id);

    EnrollmentResponseDTO updateEnrollment(Long id, EnrollmentRequestDTO dto);

    void deleteEnrollment(Long id);

    List<EnrollmentResponseDTO> getEnrollmentsByStudentId(Long studentId);

    List<EnrollmentResponseDTO> getEnrollmentsByCourseId(Long courseId);
}
