package com.courseenrollemntsystem.exception;

public class InstructorIdNotFoundException extends RuntimeException {
	@Override
	public String getMessage() {
		return "Instructor Id Not Found";
	}
}
