package com.iffat.enigma.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = OpenBeforeCloseValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidOpenCloseTime {
	String message() default "Open time must be before close time.";
	Class<?>[] groups() default {};
	Class<? extends Payload>[] payload() default {};
}
