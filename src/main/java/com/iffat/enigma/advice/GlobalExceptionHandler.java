package com.iffat.enigma.advice;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.exception.MinimumOneMonthPeriodException;
import com.iffat.enigma.exception.StallAlreadyStoredException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		List<String> messages = new ArrayList<>();

		List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();
		messages.addAll(fieldErrors.stream().map(FieldError::getDefaultMessage).toList());

		List<ObjectError> globalErrors = exception.getBindingResult().getGlobalErrors();
		messages.addAll(globalErrors.stream().map(ObjectError::getDefaultMessage).toList());

		String message = messages.stream().collect(Collectors.joining(", "));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(ApiResponse.builder()
						.errors(message)
						.build());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiResponse<?>> dataIntegrityViolationException(DataIntegrityViolationException exception) {
		String errorMessage = exception.getMessage();
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(ApiResponse.builder()
						.errors(errorMessage.contains("Duplicate") ? getFieldErrorDuplicate(errorMessage) : errorMessage)
						.build());
	}

	@ExceptionHandler(MinimumOneMonthPeriodException.class)
	public ResponseEntity<ApiResponse<?>> minimumOneMonthPeriodException(MinimumOneMonthPeriodException exception) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
	}

	@ExceptionHandler(StallAlreadyStoredException.class)
	public ResponseEntity<ApiResponse<?>> stallAlreadyStoredException(StallAlreadyStoredException exception) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<?>> exception(Exception exception) {
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage());
	}

	@ExceptionHandler(ApiNotFoundException.class)
	public ResponseEntity<ApiResponse<?>> merchantNotFoundException(ApiNotFoundException exception) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	@Override
	protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(ApiResponse.builder()
						.errors(getInvalidFormatMessageException(ex))
						.build());
	}

	private ResponseEntity<ApiResponse<?>> buildErrorResponse(HttpStatus status, String message) {
		return ResponseEntity.status(status)
				.body(ApiResponse.builder()
						.errors(message).build());
	}

	private String getInvalidFormatMessageException(HttpMessageNotReadableException exception) {

		Throwable cause = exception.getCause();
		if (cause instanceof InvalidFormatException invalidFormatException) {
			return formatInvalidValueMessage(invalidFormatException);
		}
		return exception.getMessage();
	}

	private String formatInvalidValueMessage(InvalidFormatException exception) {
		Class<?> targetType = exception.getTargetType();
		Object value = exception.getValue();

		if (targetType.isEnum()) {
			return "Invalid enum value: '" + value + "'. Allowed: " + String.join(", ", getEnumValues(targetType));
		} else if (targetType.equals(LocalTime.class)) {
			return "Invalid time format: '" + value + "'. Expected format: HH:mm (e.g., 09:30)";
		} else if (targetType.equals(LocalDate.class)) {
			return "Invalid time format: '" + value + "'. Expected format: yyyy-MM-dd (e.g., 2025-07-31)";
		}
		return exception.getMessage();
	}

	/**
	 * Mengambil nilai enumConstant dari enumType kemudian di masukan ke dalam array of string
	 *
	 * @param enumType
	 * @return array of string dari enum yang salah yang terjadi invalidFormatException
	 */
	private String[] getEnumValues(Class<?> enumType) {
		Object[] constants = enumType.getEnumConstants();
		String[] names = new String[constants.length];
		for (int i = 0; i < constants.length; i++) {
			names[i] = constants[i].toString();
		}
		return names;
	}

	private String getFieldErrorDuplicate(String message) {
		int start = message.indexOf("[") + 1;
		int end = message.indexOf("]");
		return message.substring(start, end);
	}
}
