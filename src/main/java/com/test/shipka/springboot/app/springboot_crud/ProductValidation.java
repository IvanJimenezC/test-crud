package com.test.shipka.springboot.app.springboot_crud;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.test.shipka.springboot.app.springboot_crud.entities.Product;

@Component 
public class ProductValidation implements Validator{

    @Override
    public boolean supports(Class<?> clazz) {
        
        return Product.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        
        Product product = (Product) target;
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", null, "Es requerido!");
        // ValidationUtils.rejectIfEmptyOrWhitespace(errors, "description", "NotBlank.product.description");
        // ValidationUtils.rejectIfEmptyOrWhitespace(errors, "price", "NotNull.product.price");

        if(product.getDescription() == null || product.getDescription().isBlank()){

            errors.rejectValue("description", null, "Que no CTM!ss");
        }

        if (product.getPrice() == null) {
            errors.rejectValue("price", null, "Es requerido...");
        } else if (product.getPrice() < 500) {
            errors.rejectValue("price", null, "El precio minimo es 500");
        }
    }

}
 