package com.dev.studentmanagement.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.studentmanagement.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

	boolean existsByEmailIgnoreCase(String email);

	List<Student> findByCourseIgnoreCase(String course);

	List<Student> findByLastNameContainingIgnoreCase(String lastName);
}
