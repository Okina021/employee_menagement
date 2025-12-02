package com.Okina021.employee_menagement_api.validation;

import com.Okina021.employee_menagement_api.validation.impl.CpfCnpjValidatorImpl;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CpfCnpjValidatorImpl.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface CpfCnpj {

    String message() default "Invalid document (CPF or CNPJ invalid)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
