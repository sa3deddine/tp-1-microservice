
package com.mproduits.service;

import com.mproduits.model.Product;

import java.util.List;
import java.util.Optional;

public interface IServiceProduct {

    List<Product> findAll();

    Optional<Product> findById(int id);

    Product save(Product product);

    void deleteById(int id);
}
