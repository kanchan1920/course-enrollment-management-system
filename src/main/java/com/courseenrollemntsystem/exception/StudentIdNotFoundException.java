package com.courseenrollemntsystem.exception;

public class StudentIdNotFoundException extends RuntimeException {
	@Override
	public String getMessage() {
		return "Student Not Found with ID";
	}
}
