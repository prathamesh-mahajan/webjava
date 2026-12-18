
package com.sunbeam.dto;

import lombok.ToString;

@ToString
public class ProductDTO {

    private String name;
    private Double price;
    private Integer availableQuantity;

    public ProductDTO(String name, Double price, Integer availableQuantity) {
        super();
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }
}
