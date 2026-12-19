package com.sms.course.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponseDTO {

    private Long id;
    private String courseName;
    private String courseCode;
    private String description;
    private Integer duration;
    private BigDecimal fees;
    private LocalDateTime createAt;
}
