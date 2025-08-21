package com.example.productapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BrandRequestDto {
    private String name;

    @JsonProperty("year_founded")
    private String yearFounded;

    @JsonProperty("company_age")
    private String companyAge;

    private String address;
}