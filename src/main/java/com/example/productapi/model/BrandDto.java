package com.example.productapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BrandDto {
    private String name;

    @JsonProperty("year_founded")
    private Integer yearFounded;

    @JsonProperty("company_age")
    private Integer companyAge;

    private String address;
}