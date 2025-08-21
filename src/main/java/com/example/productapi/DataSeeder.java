package com.example.productapi;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class DataSeeder {

    private static final RestTemplate restTemplate = new RestTemplate();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final String ELECTRONICS_API_URL = "http://interview.surya-digital.in/get-electronics";
    private static final String BRANDS_API_URL = "http://interview.surya-digital.in/get-electronics-brands";

    public static void main(String[] args) throws Exception {
        System.out.println("-- Inserting Brand data --");
        seedBrands();
        System.out.println("\n-- Inserting Product data --");
        seedProducts();
    }

    private static void seedBrands() throws Exception {
        String response = restTemplate.getForObject(BRANDS_API_URL, String.class);
        List<Map<String, Object>> rawBrands = objectMapper.readValue(response, new TypeReference<List<Map<String, Object>>>() {});

        rawBrands.stream()
                .filter(rawBrand -> rawBrand.get("name") instanceof String && !((String) rawBrand.get("name")).isBlank())
                .forEach(rawBrand -> {
                    String name = (String) rawBrand.get("name");
                    Integer yearFounded = (Integer) rawBrand.get("year_founded");

                    String addressStreet = "";
                    String addressCity = "";
                    String addressState = "";
                    String addressPostalCode = "";
                    String addressCountry = "";

                    if (rawBrand.containsKey("address") && rawBrand.get("address") instanceof Map) {
                        Map<String, Object> addressMap = (Map<String, Object>) rawBrand.get("address");
                        addressStreet = (String) addressMap.getOrDefault("street", "");
                        addressCity = (String) addressMap.getOrDefault("city", "");
                        addressState = (String) addressMap.getOrDefault("state", "");
                        addressPostalCode = (String) addressMap.getOrDefault("postal_code", "");
                        addressCountry = (String) addressMap.getOrDefault("country", "");
                    }

                    String sql = String.format("INSERT INTO brands (name, year_founded, address_street, address_city, address_state, address_postal_code, address_country) VALUES ('%s', %d, '%s', '%s', '%s', '%s', '%s');",
                            name.replace("'", "''"), yearFounded,
                            addressStreet.replace("'", "''"), addressCity.replace("'", "''"), addressState.replace("'", "''"),
                            addressPostalCode.replace("'", "''"), addressCountry.replace("'", "''"));
                    System.out.println(sql);
                });
    }

    private static void seedProducts() throws Exception {
        String response = restTemplate.getForObject(ELECTRONICS_API_URL, String.class);
        List<Map<String, Object>> rawProducts = objectMapper.readValue(response, new TypeReference<List<Map<String, Object>>>() {});

        rawProducts.stream()
                .filter(rawProduct -> rawProduct.containsKey("product_id") && rawProduct.get("product_id") != null)
                .forEach(rawProduct -> {
                    String productId = (String) rawProduct.get("product_id");
                    String productName = (String) rawProduct.get("product_name");
                    String brandName = (String) rawProduct.get("brand_name");
                    String categoryName = (String) rawProduct.get("category_name");
                    String descriptionText = (String) rawProduct.get("description_text");
                    Double price = (Double) rawProduct.get("price");
                    String currency = (String) rawProduct.get("currency");
                    String processor = (String) rawProduct.get("processor");
                    String memory = (String) rawProduct.get("memory");
                    String releaseDate = (String) rawProduct.get("release_date");
                    Double averageRating = (Double) rawProduct.get("average_rating");
                    Integer ratingCount = (Integer) rawProduct.get("rating_count");

                    String sql = String.format("INSERT INTO products (product_id, product_name, brand_name, category_name, description_text, price, currency, processor, memory, release_date, average_rating, rating_count) VALUES ('%s', '%s', '%s', '%s', '%s', %f, '%s', '%s', '%s', '%s', %f, %d);",
                            productId, productName.replace("'", "''"), brandName,
                            categoryName.replace("'", "''"), descriptionText != null ? descriptionText.replace("'", "''") : null,
                            price, currency, processor, memory, releaseDate, averageRating, ratingCount);
                    System.out.println(sql);
                });
    }
}