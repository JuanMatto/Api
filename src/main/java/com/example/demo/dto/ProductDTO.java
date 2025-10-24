package com.example.demo.dto;

import jakarta.validation.constraints.*;

public class ProductDTO {
    private Long id;

    @NotBlank
    private String name;
    private String description;

    @NotNull
    @PositiveOrZero
    private Double price;

    @NotNull
    @Min(0)
    private Integer stock;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
