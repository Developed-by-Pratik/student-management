package com.dev.studentmanagement.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev.studentmanagement.student.dto.StudentRequest;
import com.dev.studentmanagement.student.dto.StudentResponse;
import com.dev.studentmanagement.student.entity.Student;
import com.dev.studentmanagement.student.exception.EmailAlreadyExistsException;
import com.dev.studentmanagement.student.exception.FeatureNotImplementedException;
import com.dev.studentmanagement.student.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	private StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}


	@Override
	public StudentResponse create(StudentRequest request) {
		Student student = mapToEntity(request);
		String email = student.getEmail();

		long start = System.nanoTime();
		boolean emailExists = studentRepository.existsByEmailIgnoreCase(email);
		double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;

		System.out.printf("Email lookup: exists=%b, time=%.3f ms%n",
						  emailExists, elapsedMs);

		if (emailExists) {
			throw new EmailAlreadyExistsException(
				"Student with this email " + email + " already exists!");
		}

		studentRepository.save(student);
		return mapToDTO(student);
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

	private static Student mapToEntity(StudentRequest studentRequest) {
		return new Student(
			studentRequest.firstName(),
			studentRequest.lastName(),
			studentRequest.email(),
			studentRequest.age(),
			studentRequest.course()
		);
	}

	private static StudentResponse mapToDTO(Student student) {
		return new StudentResponse(
			student.getId(),
			student.getFirstName(),
			student.getLastName(),
			student.getEmail(),
			student.getAge(),
			student.getCourse()
		);
	}
}
