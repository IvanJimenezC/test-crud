package com.test.shipka.springboot.app.springboot_crud.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/*
    Esta es la interfaz de la anotacion personalizada IsExistDb
    Se utiliza para validar que un valor no exista en la base de datos HDP
    Se debe crear una clase que implemente la logica de validacion
    y se debe enlazar con esta anotacion mediante el atributo validatedBy
*/

@Constraint(validatedBy = IsExistDbValidation.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface IsExistDb {

    String message() default "Ya existe en la base de datos HDP";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
