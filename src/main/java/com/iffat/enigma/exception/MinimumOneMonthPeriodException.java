package com.iffat.enigma.exception;

public class MinimumOneMonthPeriodException extends RuntimeException{
	public MinimumOneMonthPeriodException() {
		super("The storage period must be at least one month.");
	}
}
