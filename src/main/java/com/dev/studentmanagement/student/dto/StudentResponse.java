package com.dev.studentmanagement.student.dto;

public record StudentResponse(
		Long id,
		String firstName,
		String lastName,
		String email,
		Integer age,
		String course) {
}
