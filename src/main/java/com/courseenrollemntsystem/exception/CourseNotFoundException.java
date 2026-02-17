package com.courseenrollemntsystem.exception;

import java.security.PublicKey;

public class CourseNotFoundException extends RuntimeException{
	@Override
	public String getMessage() {
		return "Course Not Found";
	}
}
