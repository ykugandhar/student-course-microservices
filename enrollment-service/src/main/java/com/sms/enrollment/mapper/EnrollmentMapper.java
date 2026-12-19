
package com.sms.enrollment.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.sms.enrollment.dto.EnrollmentRequestDTO;
import com.sms.enrollment.dto.EnrollmentResponseDTO;
import com.sms.enrollment.entity.Enrollment;

@Component
public class EnrollmentMapper {

    private final ModelMapper modelMapper;

    public EnrollmentMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    // Request DTO to Entity
    public Enrollment toEntity(EnrollmentRequestDTO dto) {

        Enrollment enrollment = new Enrollment();

        enrollment.setStudentId(dto.getStudentId());
        enrollment.setCourseId(dto.getCourseId());
        enrollment.setStatus(dto.getStatus());

        return enrollment;
    }

    // Entity to Response DTO
    public EnrollmentResponseDTO toResponseDTO(Enrollment enrollment) {

        EnrollmentResponseDTO dto = new EnrollmentResponseDTO();

        dto.setId(enrollment.getId());
        dto.setEnrolledAt(enrollment.getEnrolledAt());
        dto.setStatus(enrollment.getStatus());

        return dto;
    }
}
