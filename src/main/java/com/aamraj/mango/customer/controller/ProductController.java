package com.aamraj.mango.customer.controller;

import com.aamraj.mango.common.dto.ApiResponse;
import com.aamraj.mango.customer.dto.ProductDTO;
import com.aamraj.mango.customer.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Product Controller for customer-facing product APIs
 */
@RestController
@RequestMapping("/api/customer/products")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * Get all available products with pagination
     */
    @GetMapping
    public ResponseEntity<?> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                       Sort.by(sortBy).descending() : 
                       Sort.by(sortBy).ascending();
            
            Pageable pageable = PageRequest.of(page, size, sort);
            
            // For now, get all available products
            List<ProductDTO> products = productService.getAllAvailableProducts();
            
            return ResponseEntity.ok(new ApiResponse(true, "Products retrieved successfully", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving products: " + e.getMessage()));
        }
    }
    
    /**
     * Get product by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        try {
            Optional<ProductDTO> product = productService.getProductById(id);
            
            if (product.isPresent()) {
                return ResponseEntity.ok(new ApiResponse(true, "Product found", product.get()));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving product: " + e.getMessage()));
        }
    }
    
    /**
     * Search products
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchProducts(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                       Sort.by(sortBy).descending() : 
                       Sort.by(sortBy).ascending();
            
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<ProductDTO> products = productService.searchProducts(query, pageable);
            
            return ResponseEntity.ok(new ApiResponse(true, "Search results retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error searching products: " + e.getMessage()));
        }
    }
    
    /**
     * Get featured products
     */
    @GetMapping("/featured")
    public ResponseEntity<?> getFeaturedProducts() {
        try {
            List<ProductDTO> products = productService.getFeaturedProducts();
            return ResponseEntity.ok(new ApiResponse(true, "Featured products retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving featured products: " + e.getMessage()));
        }
    }
    
    /**
     * Get premium products
     */
    @GetMapping("/premium")
    public ResponseEntity<?> getPremiumProducts() {
        try {
            List<ProductDTO> products = productService.getPremiumProducts();
            return ResponseEntity.ok(new ApiResponse(true, "Premium products retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving premium products: " + e.getMessage()));
        }
    }
    
    /**
     * Get organic products
     */
    @GetMapping("/organic")
    public ResponseEntity<?> getOrganicProducts() {
        try {
            List<ProductDTO> products = productService.getOrganicProducts();
            return ResponseEntity.ok(new ApiResponse(true, "Organic products retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving organic products: " + e.getMessage()));
        }
    }
    
    /**
     * Get products by variety
     */
    @GetMapping("/variety/{variety}")
    public ResponseEntity<?> getProductsByVariety(@PathVariable String variety) {
        try {
            List<ProductDTO> products = productService.getProductsByVariety(variety);
            return ResponseEntity.ok(new ApiResponse(true, "Products by variety retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving products by variety: " + e.getMessage()));
        }
    }
    
    /**
     * Get products with filters
     */
    @GetMapping("/filter")
    public ResponseEntity<?> getProductsWithFilters(
            @RequestParam(required = false) String variety,
            @RequestParam(required = false) Boolean isPremium,
            @RequestParam(required = false) Boolean isOrganic,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                       Sort.by(sortBy).descending() : 
                       Sort.by(sortBy).ascending();
            
            Pageable pageable = PageRequest.of(page, size, sort);
            
            Page<ProductDTO> products = productService.getProductsWithFilters(
                variety, isPremium, isOrganic, minPrice, maxPrice, pageable);
            
            return ResponseEntity.ok(new ApiResponse(true, "Filtered products retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving filtered products: " + e.getMessage()));
        }
    }
    
    /**
     * Get all mango varieties
     */
    @GetMapping("/varieties")
    public ResponseEntity<?> getAllVarieties() {
        try {
            List<String> varieties = productService.getAllVarieties();
            return ResponseEntity.ok(new ApiResponse(true, "Varieties retrieved", varieties));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving varieties: " + e.getMessage()));
        }
    }
    
    /**
     * Get price range
     */
    @GetMapping("/price-range")
    public ResponseEntity<?> getPriceRange() {
        try {
            ProductService.PriceRange priceRange = productService.getPriceRange();
            return ResponseEntity.ok(new ApiResponse(true, "Price range retrieved", priceRange));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving price range: " + e.getMessage()));
        }
    }
    
    /**
     * Get in-stock products
     */
    @GetMapping("/in-stock")
    public ResponseEntity<?> getInStockProducts() {
        try {
            List<ProductDTO> products = productService.getInStockProducts();
            return ResponseEntity.ok(new ApiResponse(true, "In-stock products retrieved", products));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving in-stock products: " + e.getMessage()));
        }
    }
}