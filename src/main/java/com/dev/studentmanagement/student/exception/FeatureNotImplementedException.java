package com.dev.studentmanagement.student.exception;

public class FeatureNotImplementedException extends RuntimeException {

	public FeatureNotImplementedException(String operation) {
		super(operation + " is not implemented yet");
	}
}
