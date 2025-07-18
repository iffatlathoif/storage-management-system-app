package com.iffat.enigma.constants;

import java.time.LocalDate;

public class Constants {
	public static final String MERCHANT_NAME = "Iffat";
	public static final String MERCHANT_PHONE = "62822242123";
	public static final String PAGE_NUMBER = "0";
	public static final String PAGE_SIZE = "10";
	public static final String MERCHANT_ID = "333d8261-f9d7-4a7d-b6a7-e36803ee9654";
	public static final String STALL_ID = "44df732d-ab6d-470d-a95d-93bc87bd46dc";
	public static final String CURRENT_DATE = LocalDate.now().toString();
	public static final String NEXT_MONTH = LocalDate.now().plusMonths(1).toString();
	public static final String NEXT_MONTH_MIN_DAYS = LocalDate.now().plusMonths(1).minusDays(1).toString();
}
