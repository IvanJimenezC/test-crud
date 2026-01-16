package com.test.shipka.springboot.app.springboot_crud.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.test.shipka.springboot.app.springboot_crud.services.ProductService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/* Esta clase implementa la lógica de validación para la anotación IsExistDb, de la interfaz IsExistDb
   Se utiliza para validar que un valor exista en la base de datos 
   Utiliza el servicio ProductService para verificar la existencia del valor en la base de datos

   Despues se tiene que enlazar esta clase con IsExistDb mediante el @Constraint(validatedBy = IsExistDbVaidation.class)
*/

@Component
public class IsExistDbValidation implements ConstraintValidator<IsExistDb, String> {

    @Autowired
    private ProductService productService;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        
        return !productService.existsBySku(value);
    }



}
