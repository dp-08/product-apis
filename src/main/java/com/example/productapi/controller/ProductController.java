package com.example.productapi.controller;

import com.example.productapi.model.MergedProductDto;
import com.example.productapi.model.ProductDto;
import com.example.productapi.model.ProductRequestDto; // New Import
import com.example.productapi.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping; // New Import
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable; // New Import
import org.springframework.web.bind.annotation.PostMapping; // New Import
import org.springframework.web.bind.annotation.PutMapping; // New Import
import org.springframework.web.bind.annotation.RequestBody; // New Import
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/step1")
    public List<MergedProductDto> getStep1Products() {
        return productService.getElectronicsProducts();
    }

    @GetMapping("/step2")
    public List<ProductDto> getStep2Products(@RequestParam String release_date) {
        return productService.getProductsWithDateFilter(release_date);
    }

    @GetMapping("/step3")
    public List<ProductDto> getStep3Products(@RequestParam String category, @RequestParam String brand, @RequestParam double min_price) {
        return productService.getProductsWithAllFilters(category, brand, min_price);
    }

    @GetMapping("/step4")
    public Page<ProductDto> getStep4Products(@RequestParam String category, @RequestParam(defaultValue = "1") Integer page_number, @RequestParam(defaultValue = "10") Integer page_size) {
        return productService.getPaginatedAndFilteredProducts(category, page_number, page_size);
    }

    @GetMapping("/step5")
    public Page<ProductDto> getStep5Products(@RequestParam String category, @RequestParam(defaultValue = "1") Integer page_number, @RequestParam(defaultValue = "10") Integer page_size) {
        return productService.getPaginatedAndFilteredProducts(category, page_number, page_size);
    }

    @GetMapping("/step6")
    public Page<ProductDto> getStep6Products(@RequestParam String category, @RequestParam(defaultValue = "1") Integer page_number, @RequestParam(defaultValue = "10") Integer page_size) {
        return productService.getPaginatedAndFilteredProducts(category, page_number, page_size);
    }

    // New endpoints for Step 7

    @PostMapping("/step7/create")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductRequestDto requestDto) {
        ProductDto createdProduct = new ProductDto(productService.createProduct(requestDto));
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    @PutMapping("/step7/update/{product_id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable("product_id") String productId, @RequestBody ProductRequestDto requestDto) {
        ProductDto updatedProduct = new ProductDto(productService.updateProduct(productId, requestDto));
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    @DeleteMapping("/step7/delete/{product_id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("product_id") String productId) {
        productService.deleteProduct(productId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}