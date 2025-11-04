package com.aamraj.mango.customer.repository;

import com.aamraj.mango.customer.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for Product entity
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Find products by availability
    List<Product> findByIsAvailableTrue();
    
    // Find products by variety
    List<Product> findByVarietyIgnoreCase(String variety);
    
    // Find featured products
    List<Product> findByIsFeaturedTrueAndIsAvailableTrue();
    
    // Find premium products
    List<Product> findByIsPremiumTrueAndIsAvailableTrue();
    
    // Find organic products
    List<Product> findByIsOrganicTrueAndIsAvailableTrue();
    
    // Find products in stock
    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0 AND p.isAvailable = true")
    List<Product> findInStockProducts();
    
    // Search products by name or variety
    @Query("SELECT p FROM Product p WHERE " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.variety) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
           "AND p.isAvailable = true")
    Page<Product> searchProducts(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Find products by price range
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice AND p.isAvailable = true")
    Page<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                   @Param("maxPrice") BigDecimal maxPrice, 
                                   Pageable pageable);
    
    // Find products with filters
    @Query("SELECT p FROM Product p WHERE " +
           "(:variety IS NULL OR LOWER(p.variety) = LOWER(:variety)) AND " +
           "(:isPremium IS NULL OR p.isPremium = :isPremium) AND " +
           "(:isOrganic IS NULL OR p.isOrganic = :isOrganic) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "p.isAvailable = true")
    Page<Product> findProductsWithFilters(@Param("variety") String variety,
                                          @Param("isPremium") Boolean isPremium,
                                          @Param("isOrganic") Boolean isOrganic,
                                          @Param("minPrice") BigDecimal minPrice,
                                          @Param("maxPrice") BigDecimal maxPrice,
                                          Pageable pageable);
    
    // Find all varieties
    @Query("SELECT DISTINCT p.variety FROM Product p WHERE p.variety IS NOT NULL AND p.isAvailable = true")
    List<String> findAllVarieties();
    
    // Get price range
    @Query("SELECT MIN(p.price) FROM Product p WHERE p.isAvailable = true")
    BigDecimal findMinPrice();
    
    @Query("SELECT MAX(p.price) FROM Product p WHERE p.isAvailable = true")
    BigDecimal findMaxPrice();
}