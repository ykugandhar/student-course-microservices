package com.sms.enrollment.service;

import org.springframework.stereotype.Service;

import com.sms.enrollment.exception.DownstreamServiceUnavailableException;
import com.sms.enrollment.exception.StudentNotFoundException;
import com.sms.enrollment.feignclient.StudentClient;
import com.sms.enrollment.feignclient.dto.StudentResponseDTO;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class StudentClientService {

    private final StudentClient studentClient;

    public StudentClientService(StudentClient studentClient) {
        this.studentClient = studentClient;
    }
    
    
    @CircuitBreaker(name = "studentServiceCircuitBreaker",
            fallbackMethod = "studentFallback")
    public StudentResponseDTO getStudentById(Long id) {
    	return studentClient.getStudentById(id);
    }
    
    
    public StudentResponseDTO studentFallback(Long id, Throwable ex) {

        if (ex instanceof FeignException.NotFound) {
            throw new StudentNotFoundException(
                "Student not found with ID: " + id
            );
        }

        throw new DownstreamServiceUnavailableException(
            "Student Service is currently unavailable",
            ex
        );
    }
    
    
    
    
    
    
}
