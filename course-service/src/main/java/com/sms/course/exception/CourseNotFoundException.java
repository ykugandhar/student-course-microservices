package com.sms.course.exception;

public class CourseNotFoundException extends RuntimeException{

	public CourseNotFoundException(String message) {
		super(message);
	}
}
