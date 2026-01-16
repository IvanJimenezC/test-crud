package com.test.shipka.springboot.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;

import com.test.shipka.springboot.app.springboot_crud.entities.Product;

public interface ProductService {

    Product save(Product product);
    Optional<Product> update(Long id, Product product);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Optional<Product> delete(Long id);
    boolean existsBySku(String sku);

}
