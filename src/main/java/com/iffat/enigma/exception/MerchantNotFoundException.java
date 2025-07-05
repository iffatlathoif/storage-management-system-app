package com.iffat.enigma.exception;

public class MerchantNotFoundException extends RuntimeException{
	private static final String message = "Merchant [id=%s] is not found";

	public MerchantNotFoundException(String id) {
		super(message.formatted(id));
	}
}
