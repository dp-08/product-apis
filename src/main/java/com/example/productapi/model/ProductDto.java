package com.example.productapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private String productId;
    private String productName;
    private String brandName;
    private String categoryName;
    private String descriptionText;
    private Double price;
    private String currency;
    private String processor;
    private String memory;
    private String releaseDate;
    private Double averageRating;
    private Integer ratingCount;

    public ProductDto(Product product) {
        this.productId = product.getProductId();
        this.productName = product.getProductName();
        this.brandName = product.getBrandName();
        this.categoryName = product.getCategoryName();
        this.descriptionText = product.getDescriptionText();
        this.price = product.getPrice();
        this.currency = product.getCurrency();
        this.processor = product.getProcessor();
        this.memory = product.getMemory();
        this.releaseDate = product.getReleaseDate();
        this.averageRating = product.getAverageRating();
        this.ratingCount = product.getRatingCount();
    }
}