package com.aamraj.mango.customer.service;

import com.aamraj.mango.customer.dto.ProductDTO;
import com.aamraj.mango.customer.entity.Product;
import com.aamraj.mango.customer.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for Product operations
 */
@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    /**
     * Get all available products
     */
    public List<ProductDTO> getAllAvailableProducts() {
        return productRepository.findByIsAvailableTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Get product by ID
     */
    public Optional<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    /**
     * Get featured products
     */
    public List<ProductDTO> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrueAndIsAvailableTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Get premium products
     */
    public List<ProductDTO> getPremiumProducts() {
        return productRepository.findByIsPremiumTrueAndIsAvailableTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Get organic products
     */
    public List<ProductDTO> getOrganicProducts() {
        return productRepository.findByIsOrganicTrueAndIsAvailableTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Get products by variety
     */
    public List<ProductDTO> getProductsByVariety(String variety) {
        return productRepository.findByVarietyIgnoreCase(variety)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Search products
     */
    public Page<ProductDTO> searchProducts(String searchTerm, Pageable pageable) {
        Page<Product> products = productRepository.searchProducts(searchTerm, pageable);
        return products.map(this::convertToDTO);
    }
    
    /**
     * Get products with filters
     */
    public Page<ProductDTO> getProductsWithFilters(String variety, Boolean isPremium, Boolean isOrganic,
                                                   BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        Page<Product> products = productRepository.findProductsWithFilters(
                variety, isPremium, isOrganic, minPrice, maxPrice, pageable);
        return products.map(this::convertToDTO);
    }
    
    /**
     * Get products by price range
     */
    public Page<ProductDTO> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        Page<Product> products = productRepository.findByPriceRange(minPrice, maxPrice, pageable);
        return products.map(this::convertToDTO);
    }
    
    /**
     * Get all varieties
     */
    public List<String> getAllVarieties() {
        return productRepository.findAllVarieties();
    }
    
    /**
     * Get price range
     */
    public PriceRange getPriceRange() {
        BigDecimal minPrice = productRepository.findMinPrice();
        BigDecimal maxPrice = productRepository.findMaxPrice();
        return new PriceRange(minPrice != null ? minPrice : BigDecimal.ZERO, 
                             maxPrice != null ? maxPrice : BigDecimal.ZERO);
    }
    
    /**
     * Get in-stock products
     */
    public List<ProductDTO> getInStockProducts() {
        return productRepository.findInStockProducts()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Convert Product entity to DTO
     */
    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setVariety(product.getVariety());
        dto.setOrigin(product.getOrigin());
        dto.setPrice(product.getPrice());
        dto.setUnit(product.getUnit());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setMinOrderQuantity(product.getMinOrderQuantity());
        dto.setMaxOrderQuantity(product.getMaxOrderQuantity());
        dto.setWeightPerUnit(product.getWeightPerUnit());
        dto.setIsPremium(product.getIsPremium());
        dto.setIsOrganic(product.getIsOrganic());
        dto.setIsFeatured(product.getIsFeatured());
        dto.setIsAvailable(product.getIsAvailable());
        dto.setSeasonStart(product.getSeasonStart());
        dto.setSeasonEnd(product.getSeasonEnd());
        dto.setRipenessLevel(product.getRipenessLevel());
        dto.setShelfLifeDays(product.getShelfLifeDays());
        dto.setImageUrls(product.getImageUrls());
        dto.setTags(product.getTags());
        dto.setCaloriesPer100g(product.getCaloriesPer100g());
        dto.setSugarContent(product.getSugarContent());
        dto.setVitaminC(product.getVitaminC());
        dto.setInStock(product.isInStock());
        dto.setInSeason(product.isInSeason());
        return dto;
    }
    
    /**
     * Inner class for price range
     */
    public static class PriceRange {
        private final BigDecimal minPrice;
        private final BigDecimal maxPrice;
        
        public PriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
            this.minPrice = minPrice;
            this.maxPrice = maxPrice;
        }
        
        public BigDecimal getMinPrice() {
            return minPrice;
        }
        
        public BigDecimal getMaxPrice() {
            return maxPrice;
        }
    }
}