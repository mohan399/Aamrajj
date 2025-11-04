package com.aamraj.mango.customer.service;

import com.aamraj.mango.auth.entity.User;
import com.aamraj.mango.auth.repository.UserRepository;
import com.aamraj.mango.customer.dto.AddToCartRequest;
import com.aamraj.mango.customer.dto.CartItemDTO;
import com.aamraj.mango.customer.entity.CartItem;
import com.aamraj.mango.customer.entity.Product;
import com.aamraj.mango.customer.repository.CartItemRepository;
import com.aamraj.mango.customer.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for Cart operations
 */
@Service
@Transactional
public class CartService {
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Add item to cart
     */
    public CartItemDTO addToCart(Long userId, AddToCartRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        if (!product.getIsAvailable()) {
            throw new RuntimeException("Product is not available");
        }
        
        if (product.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock. Available: " + product.getStockQuantity());
        }
        
        if (request.getQuantity() < product.getMinOrderQuantity()) {
            throw new RuntimeException("Minimum order quantity is " + product.getMinOrderQuantity());
        }
        
        if (request.getQuantity() > product.getMaxOrderQuantity()) {
            throw new RuntimeException("Maximum order quantity is " + product.getMaxOrderQuantity());
        }
        
        // Check if item already exists in cart
        Optional<CartItem> existingCartItem = cartItemRepository.findByUserAndProduct(user, product);
        
        CartItem cartItem;
        if (existingCartItem.isPresent()) {
            cartItem = existingCartItem.get();
            int newQuantity = cartItem.getQuantity() + request.getQuantity();
            
            if (newQuantity > product.getMaxOrderQuantity()) {
                throw new RuntimeException("Total quantity exceeds maximum order quantity of " + product.getMaxOrderQuantity());
            }
            
            if (newQuantity > product.getStockQuantity()) {
                throw new RuntimeException("Total quantity exceeds available stock of " + product.getStockQuantity());
            }
            
            cartItem.setQuantity(newQuantity);
            cartItem.setSpecialInstructions(request.getSpecialInstructions());
            cartItem.updateTotalPrice();
        } else {
            cartItem = new CartItem(user, product, request.getQuantity(), product.getPrice());
            cartItem.setSpecialInstructions(request.getSpecialInstructions());
        }
        
        cartItem = cartItemRepository.save(cartItem);
        return convertToDTO(cartItem);
    }
    
    /**
     * Update cart item quantity
     */
    public CartItemDTO updateCartItemQuantity(Long userId, Long cartItemId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized access to cart item");
        }
        
        Product product = cartItem.getProduct();
        
        if (quantity < product.getMinOrderQuantity()) {
            throw new RuntimeException("Minimum order quantity is " + product.getMinOrderQuantity());
        }
        
        if (quantity > product.getMaxOrderQuantity()) {
            throw new RuntimeException("Maximum order quantity is " + product.getMaxOrderQuantity());
        }
        
        if (quantity > product.getStockQuantity()) {
            throw new RuntimeException("Insufficient stock. Available: " + product.getStockQuantity());
        }
        
        cartItem.setQuantity(quantity);
        cartItem.updateTotalPrice();
        cartItem = cartItemRepository.save(cartItem);
        
        return convertToDTO(cartItem);
    }
    
    /**
     * Remove item from cart
     */
    public void removeFromCart(Long userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized access to cart item");
        }
        
        cartItemRepository.delete(cartItem);
    }
    
    /**
     * Get user's cart
     */
    public List<CartItemDTO> getUserCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<CartItem> cartItems = cartItemRepository.findByUserOrderByCreatedAtDesc(user);
        return cartItems.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Get cart summary
     */
    public CartSummary getCartSummary(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        BigDecimal total = cartItemRepository.getCartTotal(user);
        Long itemCount = cartItemRepository.getCartItemCount(user);
        Integer totalQuantity = cartItemRepository.getTotalQuantityInCart(user);
        
        return new CartSummary(
                total != null ? total : BigDecimal.ZERO,
                itemCount != null ? itemCount : 0L,
                totalQuantity != null ? totalQuantity : 0
        );
    }
    
    /**
     * Clear user's cart
     */
    public void clearCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        cartItemRepository.deleteByUser(user);
    }
    
    /**
     * Check if product is in cart
     */
    public boolean isProductInCart(Long userId, Long productId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        return cartItemRepository.existsByUserAndProduct(user, product);
    }
    
    /**
     * Convert CartItem entity to DTO
     */
    private CartItemDTO convertToDTO(CartItem cartItem) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(cartItem.getId());
        dto.setProductId(cartItem.getProduct().getId());
        dto.setProductName(cartItem.getProduct().getName());
        dto.setProductVariety(cartItem.getProduct().getVariety());
        dto.setQuantity(cartItem.getQuantity());
        dto.setUnitPrice(cartItem.getUnitPrice());
        dto.setTotalPrice(cartItem.getTotalPrice());
        dto.setUnit(cartItem.getProduct().getUnit());
        dto.setSpecialInstructions(cartItem.getSpecialInstructions());
        dto.setIsAvailable(cartItem.getProduct().getIsAvailable());
        dto.setStockQuantity(cartItem.getProduct().getStockQuantity());
        dto.setMinOrderQuantity(cartItem.getProduct().getMinOrderQuantity());
        dto.setMaxOrderQuantity(cartItem.getProduct().getMaxOrderQuantity());
        
        // Set product image URL
        if (cartItem.getProduct().getImageUrls() != null && !cartItem.getProduct().getImageUrls().isEmpty()) {
            dto.setProductImageUrl(cartItem.getProduct().getImageUrls().get(0));
        }
        
        return dto;
    }
    
    /**
     * Inner class for cart summary
     */
    public static class CartSummary {
        private final BigDecimal totalAmount;
        private final Long itemCount;
        private final Integer totalQuantity;
        
        public CartSummary(BigDecimal totalAmount, Long itemCount, Integer totalQuantity) {
            this.totalAmount = totalAmount;
            this.itemCount = itemCount;
            this.totalQuantity = totalQuantity;
        }
        
        public BigDecimal getTotalAmount() {
            return totalAmount;
        }
        
        public Long getItemCount() {
            return itemCount;
        }
        
        public Integer getTotalQuantity() {
            return totalQuantity;
        }
    }
}