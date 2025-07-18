package com.iffat.enigma.exception;

public class StorageLocationCapacityExceededException extends RuntimeException{

	public StorageLocationCapacityExceededException() {
		super("No available capacity left at this storage location");
	}
}
