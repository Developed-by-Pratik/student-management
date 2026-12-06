package com.dev.studentmanagement.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev.studentmanagement.student.dto.StudentRequest;
import com.dev.studentmanagement.student.dto.StudentResponse;
import com.dev.studentmanagement.student.exception.FeatureNotImplementedException;

@Service
public class StudentServiceImpl implements StudentService {

	@Override
	public StudentResponse create(StudentRequest request) {
		// TODO: Map the request to an entity, check email uniqueness, save, and return a DTO.
		throw new FeatureNotImplementedException("Creating a student");
	}

	@Override
	public List<StudentResponse> findAll() {
		// TODO: Load all students and map entities to response DTOs.
		throw new FeatureNotImplementedException("Listing students");
	}

	@Override
	public StudentResponse findById(Long id) {
		// TODO: Find the student or throw StudentNotFoundException, then map to a DTO.
		throw new FeatureNotImplementedException("Finding a student");
	}

	@Override
	public StudentResponse update(Long id, StudentRequest request) {
		// TODO: Load the existing student, apply request fields, save, and map to a DTO.
		throw new FeatureNotImplementedException("Updating a student");
	}

	@Override
	public void delete(Long id) {
		// TODO: Check existence and delete the student.
		throw new FeatureNotImplementedException("Deleting a student");
	}
}
