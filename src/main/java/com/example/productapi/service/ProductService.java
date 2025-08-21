package com.example.productapi.service;

import com.example.productapi.model.Brand;
import com.example.productapi.model.BrandDto;
import com.example.productapi.model.Product;
import com.example.productapi.model.ProductDto;
import com.example.productapi.model.MergedProductDto;
import com.example.productapi.model.ProductRequestDto; // New import
import com.example.productapi.repository.BrandRepository;
import com.example.productapi.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductService(ProductRepository productRepository, BrandRepository brandRepository) {
        this.productRepository = productRepository;
        this.brandRepository = brandRepository;
    }

    public List<MergedProductDto> getElectronicsProducts() {
        List<Product> products = productRepository.findAll();
        List<Brand> brands = brandRepository.findAll();

        return products.stream()
                .map(product -> {
                    MergedProductDto mergedProduct = new MergedProductDto();
                    mergedProduct.setProductId(product.getProductId());
                    mergedProduct.setProductName(product.getProductName());
                    mergedProduct.setCategoryName(product.getCategoryName());
                    mergedProduct.setDescriptionText(product.getDescriptionText());
                    mergedProduct.setPrice(product.getPrice());
                    mergedProduct.setCurrency(product.getCurrency());
                    mergedProduct.setProcessor(product.getProcessor());
                    mergedProduct.setMemory(product.getMemory());
                    mergedProduct.setReleaseDate(product.getReleaseDate());
                    mergedProduct.setAverageRating(product.getAverageRating());
                    mergedProduct.setRatingCount(product.getRatingCount());

                    brands.stream()
                            .filter(brand -> brand.getName().equalsIgnoreCase(product.getBrandName()))
                            .findFirst()
                            .ifPresent(brand -> {
                                mergedProduct.setBrandName(brand.getName());
                                mergedProduct.setYearFounded(brand.getYearFounded());
                                mergedProduct.setAddressStreet(brand.getAddressStreet());
                                mergedProduct.setAddressCity(brand.getAddressCity());
                                mergedProduct.setAddressState(brand.getAddressState());
                                mergedProduct.setAddressPostalCode(brand.getAddressPostalCode());
                                mergedProduct.setAddressCountry(brand.getAddressCountry());
                            });
                    return mergedProduct;
                })
                .collect(Collectors.toList());
    }

    public List<ProductDto> getProductsWithDateFilter(String releaseDate) {
        return productRepository.findByReleaseDate(releaseDate).stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }

    public List<ProductDto> getProductsWithAllFilters(String category, String brand, double minPrice) {
        return productRepository.findByCategoryNameAndBrandNameAndPriceGreaterThan(category, brand, minPrice).stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }

    public Page<ProductDto> getPaginatedAndFilteredProducts(String category, Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize);
        Page<Product> productPage = productRepository.findByCategoryName(category, pageable);
        return productPage.map(ProductDto::new);
    }

    // New methods for Step 7

    public Product createProduct(ProductRequestDto requestDto) {
        Product newProduct = new Product();
        newProduct.setProductId(UUID.randomUUID().toString()); // Auto-generate UUID
        newProduct.setProductName(requestDto.getProductName());
        newProduct.setBrandName(requestDto.getBrand().getName());
        newProduct.setCategoryName(requestDto.getCategoryName());
        newProduct.setDescriptionText(requestDto.getDescriptionText());
        newProduct.setPrice(requestDto.getPrice());
        newProduct.setCurrency(requestDto.getCurrency());
        newProduct.setProcessor(requestDto.getProcessor());
        newProduct.setMemory(requestDto.getMemory());
        newProduct.setReleaseDate(requestDto.getReleaseDate());
        newProduct.setAverageRating(requestDto.getAverageRating());
        newProduct.setRatingCount(requestDto.getRatingCount());

        // This is a simplified approach, a more robust solution would check if the brand exists.
        Optional<Brand> brandOptional = brandRepository.findByName(requestDto.getBrand().getName());
        if (!brandOptional.isPresent()) {
            Brand newBrand = new Brand();
            newBrand.setName(requestDto.getBrand().getName());
            newBrand.setYearFounded(Integer.parseInt(requestDto.getBrand().getYearFounded()));
            // Assuming the address is a single string and is not parsed for simplicity
            newBrand.setAddressStreet(requestDto.getBrand().getAddress());
            brandRepository.save(newBrand);
        }

        return productRepository.save(newProduct);
    }

    public Product updateProduct(String productId, ProductRequestDto requestDto) {
        Optional<Product> productOptional = productRepository.findByProductId(productId);
        if (productOptional.isEmpty()) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        Product existingProduct = productOptional.get();
        existingProduct.setProductName(requestDto.getProductName());
        existingProduct.setBrandName(requestDto.getBrand().getName());
        existingProduct.setCategoryName(requestDto.getCategoryName());
        existingProduct.setDescriptionText(requestDto.getDescriptionText());
        existingProduct.setPrice(requestDto.getPrice());
        existingProduct.setCurrency(requestDto.getCurrency());
        existingProduct.setProcessor(requestDto.getProcessor());
        existingProduct.setMemory(requestDto.getMemory());
        existingProduct.setReleaseDate(requestDto.getReleaseDate());
        existingProduct.setAverageRating(requestDto.getAverageRating());
        existingProduct.setRatingCount(requestDto.getRatingCount());

        return productRepository.save(existingProduct);
    }

    @Transactional
    public void deleteProduct(String productId) {
        Optional<Product> productOptional = productRepository.findByProductId(productId);
        if (productOptional.isEmpty()) {
            throw new RuntimeException("Product not found with id: " + productId);
        }
        productRepository.deleteByProductId(productId);
    }
}