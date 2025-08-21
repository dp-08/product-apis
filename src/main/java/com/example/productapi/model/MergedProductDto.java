package com.example.productapi.model;

import lombok.Data;

@Data
public class MergedProductDto {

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
    private Integer yearFounded;
    private String addressStreet;
    private String addressCity;
    private String addressState;
    private String addressPostalCode;
    private String addressCountry;
}