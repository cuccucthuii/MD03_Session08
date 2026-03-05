package com.example.session08.validate;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {BookIdValidator.class})
public @interface ExistingBookId {
    String message() default "Sach khong ton tai trong he thong!!!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
