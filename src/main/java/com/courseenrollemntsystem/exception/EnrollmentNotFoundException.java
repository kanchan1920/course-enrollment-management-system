package com.courseenrollemntsystem.exception;

public class EnrollmentNotFoundException extends RuntimeException {
	@Override
	public String getMessage() {
		return "Enrollment Id Not Found";
	}
}
