package com.cairone.ms.items.models;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Product {

    private Long id;
    private String name;
    private Double price;
    private LocalDate createdAt;

}
