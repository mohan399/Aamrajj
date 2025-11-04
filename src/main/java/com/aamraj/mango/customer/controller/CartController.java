package com.aamraj.mango.customer.controller;

import com.aamraj.mango.auth.service.CustomUserDetailsService;
import com.aamraj.mango.common.dto.ApiResponse;
import com.aamraj.mango.customer.dto.AddToCartRequest;
import com.aamraj.mango.customer.dto.CartItemDTO;
import com.aamraj.mango.customer.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Cart Controller for managing user cart operations
 */
@RestController
@RequestMapping("/api/customer/cart")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    /**
     * Add item to cart
     */
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@Valid @RequestBody AddToCartRequest request) {
        try {
            Long userId = getCurrentUserId();
            CartItemDTO cartItem = cartService.addToCart(userId, request);
            return ResponseEntity.ok(new ApiResponse(true, "Item added to cart successfully", cartItem));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    /**
     * Update cart item quantity
     */
    @PutMapping("/update/{cartItemId}")
    public ResponseEntity<?> updateCartItemQuantity(
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity) {
        try {
            Long userId = getCurrentUserId();
            CartItemDTO cartItem = cartService.updateCartItemQuantity(userId, cartItemId, quantity);
            return ResponseEntity.ok(new ApiResponse(true, "Cart item updated successfully", cartItem));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    /**
     * Remove item from cart
     */
    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long cartItemId) {
        try {
            Long userId = getCurrentUserId();
            cartService.removeFromCart(userId, cartItemId);
            return ResponseEntity.ok(new ApiResponse(true, "Item removed from cart successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    /**
     * Get user's cart
     */
    @GetMapping
    public ResponseEntity<?> getUserCart() {
        try {
            Long userId = getCurrentUserId();
            List<CartItemDTO> cartItems = cartService.getUserCart(userId);
            return ResponseEntity.ok(new ApiResponse(true, "Cart retrieved successfully", cartItems));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving cart: " + e.getMessage()));
        }
    }
    
    /**
     * Get cart summary
     */
    @GetMapping("/summary")
    public ResponseEntity<?> getCartSummary() {
        try {
            Long userId = getCurrentUserId();
            CartService.CartSummary summary = cartService.getCartSummary(userId);
            return ResponseEntity.ok(new ApiResponse(true, "Cart summary retrieved successfully", summary));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error retrieving cart summary: " + e.getMessage()));
        }
    }
    
    /**
     * Clear cart
     */
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearCart() {
        try {
            Long userId = getCurrentUserId();
            cartService.clearCart(userId);
            return ResponseEntity.ok(new ApiResponse(true, "Cart cleared successfully"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error clearing cart: " + e.getMessage()));
        }
    }
    
    /**
     * Check if product is in cart
     */
    @GetMapping("/check/{productId}")
    public ResponseEntity<?> checkProductInCart(@PathVariable Long productId) {
        try {
            Long userId = getCurrentUserId();
            boolean inCart = cartService.isProductInCart(userId, productId);
            return ResponseEntity.ok(new ApiResponse(true, "Product check completed", inCart));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(new ApiResponse(false, "Error checking product in cart: " + e.getMessage()));
        }
    }
    
    /**
     * Get current user ID from security context
     */
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User not authenticated");
        }
        
        // Assuming the principal contains user details with ID
        Object principal = authentication.getPrincipal();
        if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
            // Extract user ID from the UserDetails - this depends on your UserPrincipal implementation
            // For now, we'll extract from the username (email) by looking up the user
            String email = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
            // You might want to create a method in UserService to get user ID by email
            // For now, this is a placeholder - you'll need to implement this lookup
            throw new RuntimeException("User ID extraction not implemented - please implement user lookup by email");
        }
        
        throw new RuntimeException("Invalid authentication principal");
    }
}