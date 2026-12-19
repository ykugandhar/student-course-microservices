package com.sms.enrollment.feignclient.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String phoneno;
    private String department;
    private LocalDateTime createdAt;
}
