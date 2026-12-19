package com.sms.enrollment.service;


import org.springframework.stereotype.Service;

import com.sms.enrollment.exception.CourseNotFoundException;
import com.sms.enrollment.exception.DownstreamServiceUnavailableException;
import com.sms.enrollment.feignclient.CourseClient;
import com.sms.enrollment.feignclient.dto.CourseClientResponse;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class CourseClientService {

	private final CourseClient courseClient;

	public CourseClientService(CourseClient courseClient) {
		this.courseClient = courseClient;
	}
	
	
	
	@CircuitBreaker(
		    name = "courseServiceCircuitBreaker",
		    fallbackMethod = "courseFallback"
		)
	public CourseClientResponse getCourseById(Long id) {
		return courseClient.getCourseById(id);
	}
	
	
	
	public CourseClientResponse courseFallback(Long id,Throwable ex) {
        if (ex instanceof FeignException.NotFound) {
            throw new CourseNotFoundException(
                "Course not found with ID: " + id
            );
        }

        throw new DownstreamServiceUnavailableException(
            "Course Service is currently unavailable",
            ex
        );
	}
	
	
}
