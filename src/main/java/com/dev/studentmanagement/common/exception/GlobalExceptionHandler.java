package com.dev.studentmanagement.common.exception;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dev.studentmanagement.common.dto.ApiErrorResponse;
import com.dev.studentmanagement.student.exception.EmailAlreadyExistsException;
import com.dev.studentmanagement.student.exception.FeatureNotImplementedException;
import com.dev.studentmanagement.student.exception.StudentNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ApiErrorResponse> handleEmailAlreadyExistsException(
		EmailAlreadyExistsException exception,
		HttpServletRequest request
	) {
		return errorResponse(HttpStatus.CONFLICT, exception.getMessage(), request, Map.of());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidation(
			MethodArgumentNotValidException exception,
			HttpServletRequest request) {
		Map<String, String> validationErrors = exception.getBindingResult()
				.getFieldErrors()
				.stream()
				.collect(Collectors.toMap(
						FieldError::getField,
						error -> error.getDefaultMessage() == null ? "Invalid value" : error.getDefaultMessage(),
						(first, duplicate) -> first));

		return errorResponse(HttpStatus.BAD_REQUEST, "Request validation failed", request, validationErrors);
	}

	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleStudentNotFound(
			StudentNotFoundException exception,
			HttpServletRequest request) {
		return errorResponse(HttpStatus.NOT_FOUND, exception.getMessage(), request, Map.of());
	}

	@ExceptionHandler(FeatureNotImplementedException.class)
	public ResponseEntity<ApiErrorResponse> handleNotImplemented(
			FeatureNotImplementedException exception,
			HttpServletRequest request) {
		return errorResponse(HttpStatus.NOT_IMPLEMENTED, exception.getMessage(), request, Map.of());
	}

	private ResponseEntity<ApiErrorResponse> errorResponse(
			HttpStatus status,
			String message,
			HttpServletRequest request,
			Map<String, String> validationErrors) {
		ApiErrorResponse body = new ApiErrorResponse(
				Instant.now(),
				status.value(),
				status.getReasonPhrase(),
				message,
				request.getRequestURI(),
				validationErrors);
		return ResponseEntity.status(status).body(body);
	}
}
