package com.cairone.ms.items.services;

import com.cairone.ms.items.clients.ProductFeignClient;
import com.cairone.ms.items.models.Item;
import com.cairone.ms.items.models.Product;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * ItemService provide integration with Products service trough Feign Client.
 */
@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ProductFeignClient productClient;

    @Override
    public List<Item> findAll() {
        return productClient.findAll().stream()
                .map(product -> {
                    Integer quantity = getRandomQuantity();
                    return new Item(product, quantity);
                })
                .toList();
    }

    @Override
    public Optional<Item> findById(Long id) {
        try {
            Product product = productClient.details(id);
            if (product == null) {
                return Optional.empty();
            }
            Item item = new Item(product, getRandomQuantity());
            return Optional.of(item);
        } catch (FeignException e) {
            if (e.status() >= 400 && e.status() < 500) {
                return Optional.empty(); // Handle 4xx errors gracefully
            }
            throw e; // Re-throw for other cases
        }
    }


    @Override
    public Product save(Product product) {
        return productClient.create(product);
    }

    @Override
    public Product update(Product product, Long id) {
        return productClient.update(product, id);
    }

    @Override
    public void delete(Long id) {
        productClient.delete(id);
    }

    private Integer getRandomQuantity() {
        Random random = new Random();
        return random.nextInt(10) + 1;
    }
}
