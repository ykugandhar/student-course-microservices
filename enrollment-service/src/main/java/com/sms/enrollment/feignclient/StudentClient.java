package com.sms.enrollment.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sms.enrollment.feignclient.dto.StudentResponseDTO;


@FeignClient(value = "student-service")
public interface StudentClient {

	@GetMapping("/student/{id}")
    public StudentResponseDTO getStudentById(
            @PathVariable Long id);
}
