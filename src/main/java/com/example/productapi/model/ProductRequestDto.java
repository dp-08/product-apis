package com.example.productapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProductRequestDto {

    @JsonProperty("product_name")
    private String productName;

    private BrandRequestDto brand;

    @JsonProperty("category_name")
    private String categoryName;

    @JsonProperty("description_text")
    private String descriptionText;

    private Double price;

    private String currency;

    private String processor;

    private String memory;

    @JsonProperty("release_date")
    private String releaseDate;

    @JsonProperty("average_rating")
    private Double averageRating;

    @JsonProperty("rating_count")
    private Integer ratingCount;
}