package Aamraj.repository;

import Aamraj.entity.Hub;
import Aamraj.entity.Product;
import Aamraj.entity.StockMovement;
import Aamraj.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    
    // Basic queries
    List<StockMovement> findByHubOrderByMovementDateDesc(Hub hub);
    
    List<StockMovement> findByProductOrderByMovementDateDesc(Product product);
    
    List<StockMovement> findByHubAndProductOrderByMovementDateDesc(Hub hub, Product product);
    
    List<StockMovement> findByPerformedByOrderByMovementDateDesc(User performedBy);
    
    // Movement type queries
    List<StockMovement> findByHubAndMovementTypeOrderByMovementDateDesc(Hub hub, 
                                                                        StockMovement.MovementType movementType);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND sm.movementType IN :movementTypes " +
           "ORDER BY sm.movementDate DESC")
    List<StockMovement> findByHubAndMovementTypes(@Param("hub") Hub hub, 
                                                 @Param("movementTypes") List<StockMovement.MovementType> movementTypes);
    
    // Date range queries
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate ORDER BY sm.movementDate DESC")
    List<StockMovement> findByHubAndMovementDateBetween(@Param("hub") Hub hub,
                                                       @Param("startDate") LocalDateTime startDate,
                                                       @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.product = :product AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate ORDER BY sm.movementDate DESC")
    List<StockMovement> findByProductAndMovementDateBetween(@Param("product") Product product,
                                                           @Param("startDate") LocalDateTime startDate,
                                                           @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND sm.product = :product AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate ORDER BY sm.movementDate DESC")
    List<StockMovement> findByHubAndProductAndMovementDateBetween(@Param("hub") Hub hub,
                                                                 @Param("product") Product product,
                                                                 @Param("startDate") LocalDateTime startDate,
                                                                 @Param("endDate") LocalDateTime endDate);
    
    // Recent movements
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate >= :since ORDER BY sm.movementDate DESC")
    List<StockMovement> findRecentMovementsByHub(@Param("hub") Hub hub, 
                                                @Param("since") LocalDateTime since);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.product = :product AND " +
           "sm.movementDate >= :since ORDER BY sm.movementDate DESC")
    List<StockMovement> findRecentMovementsByProduct(@Param("product") Product product, 
                                                    @Param("since") LocalDateTime since);
    
    // Reference-based queries
    List<StockMovement> findByReferenceNumberOrderByMovementDateDesc(String referenceNumber);
    
    List<StockMovement> findByReferenceTypeOrderByMovementDateDesc(StockMovement.ReferenceType referenceType);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND sm.referenceType = :referenceType " +
           "ORDER BY sm.movementDate DESC")
    List<StockMovement> findByHubAndReferenceType(@Param("hub") Hub hub, 
                                                 @Param("referenceType") StockMovement.ReferenceType referenceType);
    
    // Batch tracking
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND sm.batchNumber = :batchNumber " +
           "ORDER BY sm.movementDate DESC")
    List<StockMovement> findByHubAndBatchNumber(@Param("hub") Hub hub, 
                                               @Param("batchNumber") String batchNumber);
    
    List<StockMovement> findByBatchNumberOrderByMovementDateDesc(String batchNumber);
    
    // Search and filter queries
    @Query("SELECT sm FROM StockMovement sm JOIN sm.product p WHERE sm.hub = :hub AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.variety) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(sm.batchNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(sm.referenceNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(sm.notes) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
           "ORDER BY sm.movementDate DESC")
    Page<StockMovement> searchMovementsByHub(@Param("hub") Hub hub, 
                                            @Param("searchTerm") String searchTerm, 
                                            Pageable pageable);
    
    // Advanced filtering
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "(:movementType IS NULL OR sm.movementType = :movementType) AND " +
           "(:referenceType IS NULL OR sm.referenceType = :referenceType) AND " +
           "(:startDate IS NULL OR sm.movementDate >= :startDate) AND " +
           "(:endDate IS NULL OR sm.movementDate <= :endDate) AND " +
           "(:minQuantity IS NULL OR sm.quantity >= :minQuantity) AND " +
           "(:maxQuantity IS NULL OR sm.quantity <= :maxQuantity) " +
           "ORDER BY sm.movementDate DESC")
    Page<StockMovement> findMovementsWithFilters(
            @Param("hub") Hub hub,
            @Param("movementType") StockMovement.MovementType movementType,
            @Param("referenceType") StockMovement.ReferenceType referenceType,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("minQuantity") Double minQuantity,
            @Param("maxQuantity") Double maxQuantity,
            Pageable pageable);
    
    // Statistics queries
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_IN', 'TRANSFER_IN', 'ADJUSTMENT_IN') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.hub = :hub")
    Double getTotalInboundQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_OUT', 'TRANSFER_OUT', 'ADJUSTMENT_OUT', 'SALE') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.hub = :hub")
    Double getTotalOutboundQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_IN', 'TRANSFER_IN', 'ADJUSTMENT_IN') " +
           "THEN sm.quantity ELSE -sm.quantity END) FROM StockMovement sm WHERE sm.hub = :hub")
    Double getNetQuantityMovementByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_IN', 'TRANSFER_IN', 'ADJUSTMENT_IN') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.product = :product")
    Double getTotalInboundQuantityByProduct(@Param("product") Product product);
    
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_OUT', 'TRANSFER_OUT', 'ADJUSTMENT_OUT', 'SALE') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.product = :product")
    Double getTotalOutboundQuantityByProduct(@Param("product") Product product);
    
    // Date-based statistics
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_IN', 'TRANSFER_IN', 'ADJUSTMENT_IN') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate")
    Double getTotalInboundQuantityByHubAndDateRange(@Param("hub") Hub hub,
                                                   @Param("startDate") LocalDateTime startDate,
                                                   @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(CASE WHEN sm.movementType IN ('STOCK_OUT', 'TRANSFER_OUT', 'ADJUSTMENT_OUT', 'SALE') " +
           "THEN sm.quantity ELSE 0 END) FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate")
    Double getTotalOutboundQuantityByHubAndDateRange(@Param("hub") Hub hub,
                                                    @Param("startDate") LocalDateTime startDate,
                                                    @Param("endDate") LocalDateTime endDate);
    
    // Count queries
    @Query("SELECT COUNT(sm) FROM StockMovement sm WHERE sm.hub = :hub")
    Long countMovementsByHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(sm) FROM StockMovement sm WHERE sm.product = :product")
    Long countMovementsByProduct(@Param("product") Product product);
    
    @Query("SELECT COUNT(sm) FROM StockMovement sm WHERE sm.hub = :hub AND sm.movementType = :movementType")
    Long countMovementsByHubAndType(@Param("hub") Hub hub, 
                                   @Param("movementType") StockMovement.MovementType movementType);
    
    @Query("SELECT COUNT(sm) FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate")
    Long countMovementsByHubAndDateRange(@Param("hub") Hub hub,
                                        @Param("startDate") LocalDateTime startDate,
                                        @Param("endDate") LocalDateTime endDate);
    
    // Top products by movement volume
    @Query("SELECT sm.product, SUM(sm.quantity) as totalQuantity FROM StockMovement sm " +
           "WHERE sm.hub = :hub AND sm.movementDate BETWEEN :startDate AND :endDate " +
           "GROUP BY sm.product ORDER BY totalQuantity DESC")
    List<Object[]> findTopProductsByMovementVolume(@Param("hub") Hub hub,
                                                  @Param("startDate") LocalDateTime startDate,
                                                  @Param("endDate") LocalDateTime endDate,
                                                  Pageable pageable);
    
    // Movement frequency analysis
    @Query("SELECT DATE(sm.movementDate) as movementDate, COUNT(sm) as movementCount, " +
           "SUM(sm.quantity) as totalQuantity FROM StockMovement sm " +
           "WHERE sm.hub = :hub AND sm.movementDate BETWEEN :startDate AND :endDate " +
           "GROUP BY DATE(sm.movementDate) ORDER BY movementDate DESC")
    List<Object[]> getDailyMovementSummary(@Param("hub") Hub hub,
                                          @Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate);
    
    // User activity tracking
    @Query("SELECT sm FROM StockMovement sm WHERE sm.performedBy = :user AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate ORDER BY sm.movementDate DESC")
    List<StockMovement> findMovementsByUserAndDateRange(@Param("user") User user,
                                                       @Param("startDate") LocalDateTime startDate,
                                                       @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT sm.performedBy, COUNT(sm) as movementCount FROM StockMovement sm " +
           "WHERE sm.hub = :hub AND sm.movementDate BETWEEN :startDate AND :endDate " +
           "GROUP BY sm.performedBy ORDER BY movementCount DESC")
    List<Object[]> findTopUsersByMovementCount(@Param("hub") Hub hub,
                                              @Param("startDate") LocalDateTime startDate,
                                              @Param("endDate") LocalDateTime endDate);
    
    // Last movement tracking
    @Query("SELECT sm FROM StockMovement sm WHERE sm.hub = :hub AND sm.product = :product " +
           "ORDER BY sm.movementDate DESC LIMIT 1")
    StockMovement findLastMovementByHubAndProduct(@Param("hub") Hub hub, 
                                                 @Param("product") Product product);
    
    @Query("SELECT sm FROM StockMovement sm WHERE sm.batchNumber = :batchNumber " +
           "ORDER BY sm.movementDate DESC LIMIT 1")
    StockMovement findLastMovementByBatch(@Param("batchNumber") String batchNumber);
    
    // Movement trend analysis
    @Query("SELECT sm.movementType, COUNT(sm) as count, SUM(sm.quantity) as totalQuantity " +
           "FROM StockMovement sm WHERE sm.hub = :hub AND " +
           "sm.movementDate BETWEEN :startDate AND :endDate " +
           "GROUP BY sm.movementType ORDER BY totalQuantity DESC")
    List<Object[]> getMovementTypeAnalysis(@Param("hub") Hub hub,
                                          @Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate);
}