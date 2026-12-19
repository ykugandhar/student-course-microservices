
package com.sms.enrollment.dto;

import java.time.LocalDateTime;

import com.sms.enrollment.feignclient.dto.CourseClientResponse;
import com.sms.enrollment.feignclient.dto.StudentResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponseDTO {

    private Long id;

    private StudentResponseDTO student;

    private CourseClientResponse course;

    private LocalDateTime enrolledAt;

    private String status;
}
