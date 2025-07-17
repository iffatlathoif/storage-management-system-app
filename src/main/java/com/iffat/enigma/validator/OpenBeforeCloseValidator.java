package com.iffat.enigma.validator;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class OpenBeforeCloseValidator implements ConstraintValidator<ValidOpenCloseTime, Object> {

	@Override
	public boolean isValid(Object value, ConstraintValidatorContext context) {
		if (value instanceof StorageLocationRequest request) {
			if (request.getOpenTime() == null || request.getCloseTime() == null) {
				return true; // @NotNull can handle this
			}
			return request.getOpenTime().isBefore(request.getCloseTime());
		}
		return false;
	}
}
