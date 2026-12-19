package com.sms.enrollment.exception;


import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private ErrorResponse buildErrorResponse(
			HttpStatus status,String message,HttpServletRequest request) {
		
		return new ErrorResponse(
				LocalDateTime.now(),
				status.value(),
				status.getReasonPhrase(),
				message,
				request.getRequestURI());
	}
	
	@ExceptionHandler(EnrollmentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handelEnrollmentNotFound(
			EnrollmentNotFoundException ex, HttpServletRequest request){
		
		return new ResponseEntity<>(
				buildErrorResponse(HttpStatus.NOT_FOUND,ex.getMessage(),request),
				HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handelStudentNotFound(
			StudentNotFoundException ex, HttpServletRequest request){
		
		return new ResponseEntity<>(
				buildErrorResponse(HttpStatus.NOT_FOUND,ex.getMessage(),request),
				HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(CourseNotFoundException.class)
	public ResponseEntity<ErrorResponse> handelCourseNotFound(
			CourseNotFoundException ex, HttpServletRequest request){
		
		return new ResponseEntity<>(
				buildErrorResponse(HttpStatus.NOT_FOUND,ex.getMessage(),request),
				HttpStatus.NOT_FOUND);
	}
	
	
	
	   // Duplicate course code
    @ExceptionHandler(DuplicateEnrollmentException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateCourseCode(
    		DuplicateEnrollmentException ex,
            HttpServletRequest request) {

        return new ResponseEntity<>(
        		buildErrorResponse(HttpStatus.CONFLICT,ex.getMessage(),request),
        		HttpStatus.CONFLICT);
    }

    
    // Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return new ResponseEntity<>(
                buildErrorResponse(HttpStatus.BAD_REQUEST, message, request),
                HttpStatus.BAD_REQUEST
        );
    }
    
    
    // Database constraint errors
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseErrors(
            DataIntegrityViolationException ex, HttpServletRequest request) {

        return new ResponseEntity<>(
                buildErrorResponse(
                        HttpStatus.CONFLICT,
                        "Database constraint violation. Check for duplicate or invalid data.",
                        request),
                HttpStatus.CONFLICT
        );
    }
    
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(
            Exception ex, HttpServletRequest request) {

        return new ResponseEntity<>(
                buildErrorResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "An unexpected internal server error occurred.",
                        request),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
	
    
    @ExceptionHandler(DownstreamServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleServiceUnavailable(
            DownstreamServiceUnavailableException ex,
            HttpServletRequest request) {

        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "Service Unavailable",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(error);
    }
	
}
