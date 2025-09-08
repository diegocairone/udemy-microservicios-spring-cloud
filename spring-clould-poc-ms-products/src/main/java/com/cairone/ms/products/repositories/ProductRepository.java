package com.cairone.ms.products.repositories;

import com.cairone.ms.products.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
