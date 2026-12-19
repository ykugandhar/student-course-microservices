package com.sms.course.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CourseRequestDTO {

	
    @NotBlank(message = "Course name is required")
    @Size(min = 2, max = 100,
          message = "Course name must be between 2 and 100 characters")
    private String courseName;

    @NotBlank(message = "Course code is required")
    @Size(min = 2, max = 20,
          message = "Course code must be between 2 and 20 characters")
    private String courseCode;

    @Size(max = 1000,message = "Description cannot exceed 1000 characters")
    private String description;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer duration;

    @NotNull(message = "Course fees are required")
    @DecimalMin(value = "0.0", inclusive = true,
                message = "Course fees cannot be negative")
    private BigDecimal fees;
}
