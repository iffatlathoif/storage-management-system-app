package com.iffat.enigma.exception;

public class ApiNotFoundException extends RuntimeException {
	private static final String MESSAGE = "%s [%s=%s] is not found";

	public ApiNotFoundException(String id, String field, String resource) {
		super(MESSAGE.formatted(resource, field, id));
	}
}
