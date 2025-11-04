package com.aamraj.mango.customer.repository;

import com.aamraj.mango.auth.entity.User;
import com.aamraj.mango.customer.entity.CartItem;
import com.aamraj.mango.customer.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for CartItem entity
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    // Find all cart items for a user
    List<CartItem> findByUserOrderByCreatedAtDesc(User user);
    
    // Find cart item by user and product
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    
    // Check if product exists in user's cart
    boolean existsByUserAndProduct(User user, Product product);
    
    // Get cart total for user
    @Query("SELECT SUM(c.totalPrice) FROM CartItem c WHERE c.user = :user")
    BigDecimal getCartTotal(@Param("user") User user);
    
    // Get cart item count for user
    @Query("SELECT COUNT(c) FROM CartItem c WHERE c.user = :user")
    Long getCartItemCount(@Param("user") User user);
    
    // Get total quantity in cart for user
    @Query("SELECT SUM(c.quantity) FROM CartItem c WHERE c.user = :user")
    Integer getTotalQuantityInCart(@Param("user") User user);
    
    // Delete all cart items for user
    void deleteByUser(User user);
    
    // Find cart items by user ID
    List<CartItem> findByUserId(Long userId);
}