package com.iffat.enigma.exception;

public class ApiNotFoundException extends RuntimeException {
	private static final String MESSAGE = "%s [id=%s] is not found";

	public ApiNotFoundException(String id, String resource) {
		super(MESSAGE.formatted(resource, id));
	}
}
