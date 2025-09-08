package com.cairone.ms.items.controllers;

import com.cairone.ms.items.models.Item;
import com.cairone.ms.items.models.Product;
import com.cairone.ms.items.services.ItemService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@RestController
@RequiredArgsConstructor
@RefreshScope
public class ItemController {

    private final ItemService itemService;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    @Value("${configuracion.text:}")
    private String texto;

    @GetMapping("config")
    public ResponseEntity<?> fetchConfig(
            @Value("${server.port}") String serverPort
    ) {
        Map<String, String> configMap = Map.of(
                "texto", texto,
                "serverPort", serverPort
        );
        return ResponseEntity.ok(configMap);
    }

    @GetMapping
    public ResponseEntity<List<Item>> findAll() {
        log.info("ItemController - findAll - texto: {}", texto);
        return ResponseEntity.ok(itemService.findAll());
    }

    @CircuitBreaker(name = "itemService", fallbackMethod = "fallbackFindById")
    @GetMapping("{id}")
    public ResponseEntity<Item> findById(@PathVariable Long id) {
        return itemService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<Item> fallbackFindById(Long id, Throwable throwable) {
        log.info("Fallback triggered for item with id: {}", id);
        // Create a default product and item
        Product product = new Product();
        product.setId(id);
        product.setCreatedAt(LocalDate.now());
        product.setName("Default Product");
        product.setPrice(500.00);
        Item item = new Item(product, 5);
        return ResponseEntity.ok(item);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody Product product) {
        log.info("ItemController - create - product: {}", product);
        return itemService.save(product);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PutMapping("/{id}")
    public Product update(@RequestBody Product product, @PathVariable Long id) {
        log.info("ItemController - update - id: {}, product: {}", id, product);
        return itemService.update(product, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        log.info("ItemController - delete - id: {}", id);
        itemService.delete(id);
    }

    /*
    @GetMapping("{id}")
    public ResponseEntity<Item> findById(@PathVariable Long id) {

        Optional<Item> itemOptional = circuitBreakerFactory.create("itemService")
                .run(() -> itemService.findById(id), throwable -> {
                    // Handle the fallback logic here
                    // For example, return a default item
                    log.info("Fallback triggered for item with id: {}", id);
                    // Create a default product and item
                    Product product = new Product();
                    product.setId(id);
                    product.setCreatedAt(LocalDate.now());
                    product.setName("Default Product");
                    product.setPrice(500.00);
                    Item item = new Item(product, 5);
                    return Optional.of(item);
                });

        return itemOptional
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
     */
}
