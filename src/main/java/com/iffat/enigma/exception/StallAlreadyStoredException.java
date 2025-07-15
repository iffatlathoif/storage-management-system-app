package com.iffat.enigma.exception;

public class StallAlreadyStoredException extends RuntimeException{
	public StallAlreadyStoredException() {
		super("A Stall cannot be stored in multiple locations on the same date.");
	}
}
