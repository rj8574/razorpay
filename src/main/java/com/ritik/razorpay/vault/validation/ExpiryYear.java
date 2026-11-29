package com.ritik.razorpay.vault.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotBlank;

import java.lang.annotation.*;
import java.util.List;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = {})
public @interface ExpiryYear {
    String message() default "Expiry year can't be past";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
