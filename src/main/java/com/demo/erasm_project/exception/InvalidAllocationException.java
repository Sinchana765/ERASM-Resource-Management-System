package com.demo.erasm_project.exception;

public class InvalidAllocationException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InvalidAllocationException(String message) {
		super(message);
	}
}