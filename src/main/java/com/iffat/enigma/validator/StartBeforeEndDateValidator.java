package com.iffat.enigma.validator;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class StartBeforeEndDateValidator implements ConstraintValidator<ValidDateRange, Object> {

	@Override
	public boolean isValid(Object value, ConstraintValidatorContext context) {
		if (value instanceof StorageTransactionRequest request) {
			LocalDate startDate = request.getStartDate();
			LocalDate endDate = request.getEndDate();

			if (startDate == null || endDate == null) {
				return true;
			}

			return startDate.isBefore(endDate);
		}
		return false;
	}
}
