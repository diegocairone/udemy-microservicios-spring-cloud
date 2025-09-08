package com.cairone.ms.items.services;

import com.cairone.ms.items.models.Item;
import com.cairone.ms.items.models.Product;

import java.util.List;
import java.util.Optional;

public interface ItemService {

    List<Item> findAll();

    Optional<Item> findById(Long id);

    Product save(Product product);

    Product update(Product product, Long id);

    void delete(Long id);

}
