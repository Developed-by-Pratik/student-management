package com.dev.studentmanagement.student.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.studentmanagement.student.dto.StudentRequest;
import com.dev.studentmanagement.student.dto.StudentResponse;
import com.dev.studentmanagement.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@PostMapping
	public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request) {
		StudentResponse created = studentService.create(request);
		return ResponseEntity.created(URI.create("/api/v1/students/" + created.id())).body(created);
	}

	@GetMapping
	public ResponseEntity<List<StudentResponse>> findAll() {
		return ResponseEntity.ok(studentService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudentResponse> findById(@PathVariable Long id) {
		return ResponseEntity.ok(studentService.findById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<StudentResponse> update(
			@PathVariable Long id,
			@Valid @RequestBody StudentRequest request) {
		return ResponseEntity.ok(studentService.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		studentService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
