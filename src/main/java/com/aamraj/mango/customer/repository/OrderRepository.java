package com.aamraj.mango.customer.repository;

import com.aamraj.mango.auth.entity.User;
import com.aamraj.mango.customer.entity.Order;
import com.aamraj.mango.customer.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Order entity
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Find orders by customer
    Page<Order> findByCustomerOrderByOrderDateDesc(User customer, Pageable pageable);
    
    // Find order by order number
    Optional<Order> findByOrderNumber(String orderNumber);
    
    // Find orders by customer and status
    List<Order> findByCustomerAndStatus(User customer, OrderStatus status);
    
    // Find recent orders for customer
    @Query("SELECT o FROM Order o WHERE o.customer = :customer AND o.orderDate >= :fromDate ORDER BY o.orderDate DESC")
    List<Order> findRecentOrders(@Param("customer") User customer, @Param("fromDate") LocalDateTime fromDate);
    
    // Find orders by status
    List<Order> findByStatus(OrderStatus status);
    
    // Find orders by date range
    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate ORDER BY o.orderDate DESC")
    List<Order> findOrdersByDateRange(@Param("startDate") LocalDateTime startDate, 
                                      @Param("endDate") LocalDateTime endDate);
    
    // Find orders pending delivery
    @Query("SELECT o FROM Order o WHERE o.status IN ('CONFIRMED', 'PACKED', 'SHIPPED', 'OUT_FOR_DELIVERY')")
    List<Order> findPendingDeliveryOrders();
    
    // Find orders by delivery partner
    List<Order> findByDeliveryPartnerId(Long deliveryPartnerId);
    
    // Find orders by hub
    List<Order> findByHubId(Long hubId);
    
    // Count orders by customer
    @Query("SELECT COUNT(o) FROM Order o WHERE o.customer = :customer")
    Long countOrdersByCustomer(@Param("customer") User customer);
    
    // Get next order number sequence
    @Query("SELECT COALESCE(MAX(CAST(SUBSTRING(o.orderNumber, 4) AS long)), 0) FROM Order o WHERE o.orderNumber LIKE 'AMJ%'")
    Long getMaxOrderSequence();
}