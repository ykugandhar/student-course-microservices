package com.sms.course.exception;

public class DuplicateCourseCodeException extends RuntimeException{

	public DuplicateCourseCodeException(String message) {
		super(message);
	}
}
