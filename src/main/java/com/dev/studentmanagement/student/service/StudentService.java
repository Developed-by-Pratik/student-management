package com.dev.studentmanagement.student.service;

import java.util.List;

import com.dev.studentmanagement.student.dto.StudentRequest;
import com.dev.studentmanagement.student.dto.StudentResponse;

public interface StudentService {

	StudentResponse create(StudentRequest request);

	List<StudentResponse> findAll();

	StudentResponse findById(Long id);

	StudentResponse update(Long id, StudentRequest request);

	void delete(Long id);
}
