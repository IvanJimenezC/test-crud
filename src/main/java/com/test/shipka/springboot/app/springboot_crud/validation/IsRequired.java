package com.test.shipka.springboot.app.springboot_crud.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

//Esta clase solo valida String vacios o null

//Aqui se enlaza la anotacion con la clase que hace la validacion (RequiredValidation)
@Constraint(validatedBy = RequiredValidation.class )
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD })
public @interface IsRequired {

    String message() default "es requerido LPM ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
