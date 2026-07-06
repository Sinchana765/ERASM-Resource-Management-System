package com.demo.erasm_project.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFoundException(
			ResourceNotFoundException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InvalidAllocationException.class)
	public ResponseEntity<String> handleInvalidAllocationException(
			InvalidAllocationException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGeneralException(
			Exception exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}