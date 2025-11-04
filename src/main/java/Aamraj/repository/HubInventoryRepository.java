package Aamraj.repository;

import Aamraj.entity.Hub;
import Aamraj.entity.HubInventory;
import Aamraj.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface HubInventoryRepository extends JpaRepository<HubInventory, Long> {
    
    // Basic queries
    List<HubInventory> findByHubAndIsActiveTrue(Hub hub);
    
    List<HubInventory> findByProductAndIsActiveTrue(Product product);
    
    Optional<HubInventory> findByHubAndProductAndIsActiveTrue(Hub hub, Product product);
    
    List<HubInventory> findByHubAndBatchNumber(Hub hub, String batchNumber);
    
    // Stock level queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.availableQuantity > 0")
    List<HubInventory> findAvailableStockByHub(@Param("hub") Hub hub);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.product = :product AND hi.isActive = true AND " +
           "hi.availableQuantity > 0")
    List<HubInventory> findAvailableStockByProduct(@Param("product") Product product);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.product = :product AND " +
           "hi.isActive = true AND hi.availableQuantity >= :requiredQuantity")
    List<HubInventory> findSufficientStockByHubAndProduct(@Param("hub") Hub hub, 
                                                          @Param("product") Product product,
                                                          @Param("requiredQuantity") Double requiredQuantity);
    
    // Low stock alerts
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.availableQuantity <= hi.reorderLevel")
    List<HubInventory> findLowStockByHub(@Param("hub") Hub hub);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "hi.availableQuantity <= hi.reorderLevel")
    List<HubInventory> findAllLowStockItems();
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND hi.lowStockAlert = true")
    List<HubInventory> findItemsWithLowStockAlert();
    
    // Quality-based queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.qualityGrade = :qualityGrade")
    List<HubInventory> findByHubAndQualityGrade(@Param("hub") Hub hub, 
                                               @Param("qualityGrade") HubInventory.QualityGrade qualityGrade);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.ripenessLevel = :ripenessLevel")
    List<HubInventory> findByHubAndRipenessLevel(@Param("hub") Hub hub, 
                                                @Param("ripenessLevel") HubInventory.RipenessLevel ripenessLevel);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND hi.qualityAlert = true")
    List<HubInventory> findItemsWithQualityAlert();
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND hi.qualityScore < :minScore")
    List<HubInventory> findItemsWithLowQualityScore(@Param("minScore") Double minScore);
    
    // Expiry-based queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.expiryDate BETWEEN :startDate AND :endDate")
    List<HubInventory> findByHubAndExpiryDateBetween(@Param("hub") Hub hub,
                                                    @Param("startDate") LocalDate startDate,
                                                    @Param("endDate") LocalDate endDate);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "hi.expiryDate <= :expiryDate")
    List<HubInventory> findExpiringBefore(@Param("expiryDate") LocalDate expiryDate);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND hi.expiryAlert = true")
    List<HubInventory> findItemsWithExpiryAlert();
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "hi.expiryDate < CURRENT_DATE")
    List<HubInventory> findExpiredItems();
    
    // Storage-based queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.storageType = :storageType")
    List<HubInventory> findByHubAndStorageType(@Param("hub") Hub hub, 
                                              @Param("storageType") HubInventory.StorageType storageType);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.storageLocation = :location")
    List<HubInventory> findByHubAndStorageLocation(@Param("hub") Hub hub, 
                                                  @Param("location") String location);
    
    // Supplier-based queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "hi.supplierCode = :supplierCode")
    List<HubInventory> findBySupplierCode(@Param("supplierCode") String supplierCode);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.supplierName LIKE %:supplierName%")
    List<HubInventory> findByHubAndSupplierName(@Param("hub") Hub hub, 
                                               @Param("supplierName") String supplierName);
    
    // Search and filter queries
    @Query("SELECT hi FROM HubInventory hi JOIN hi.product p WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.variety) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(hi.batchNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(hi.supplierName) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<HubInventory> searchInventoryByHub(@Param("hub") Hub hub, 
                                           @Param("searchTerm") String searchTerm, 
                                           Pageable pageable);
    
    // Advanced filtering
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "(:status IS NULL OR hi.status = :status) AND " +
           "(:qualityGrade IS NULL OR hi.qualityGrade = :qualityGrade) AND " +
           "(:ripenessLevel IS NULL OR hi.ripenessLevel = :ripenessLevel) AND " +
           "(:storageType IS NULL OR hi.storageType = :storageType) AND " +
           "(:minQuantity IS NULL OR hi.availableQuantity >= :minQuantity) AND " +
           "(:maxQuantity IS NULL OR hi.availableQuantity <= :maxQuantity) AND " +
           "(:startDate IS NULL OR hi.expiryDate >= :startDate) AND " +
           "(:endDate IS NULL OR hi.expiryDate <= :endDate)")
    Page<HubInventory> findInventoryWithFilters(
            @Param("hub") Hub hub,
            @Param("status") HubInventory.InventoryStatus status,
            @Param("qualityGrade") HubInventory.QualityGrade qualityGrade,
            @Param("ripenessLevel") HubInventory.RipenessLevel ripenessLevel,
            @Param("storageType") HubInventory.StorageType storageType,
            @Param("minQuantity") Double minQuantity,
            @Param("maxQuantity") Double maxQuantity,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable);
    
    // Quality control queries
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.requiresQualityCheck = true")
    List<HubInventory> findItemsRequiringQualityCheck(@Param("hub") Hub hub);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "(hi.lastQualityCheckDate IS NULL OR hi.lastQualityCheckDate < :checkDate)")
    List<HubInventory> findItemsNeedingQualityInspection(@Param("checkDate") LocalDateTime checkDate);
    
    // Statistics queries
    @Query("SELECT SUM(hi.availableQuantity) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalAvailableQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(hi.totalQuantity) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(hi.reservedQuantity) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalReservedQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(hi.damagedQuantity) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalDamagedQuantityByHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(hi) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    Long countInventoryItemsByHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(hi) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.availableQuantity <= hi.reorderLevel")
    Long countLowStockItemsByHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(hi) FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.expiryDate <= :expiryDate")
    Long countExpiringItemsByHub(@Param("hub") Hub hub, @Param("expiryDate") LocalDate expiryDate);
    
    // Value calculations
    @Query("SELECT SUM(hi.availableQuantity * hi.currentSellingPrice) FROM HubInventory hi " +
           "WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalInventoryValueByHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(hi.availableQuantity * hi.purchasePrice) FROM HubInventory hi " +
           "WHERE hi.hub = :hub AND hi.isActive = true")
    Double getTotalInventoryCostByHub(@Param("hub") Hub hub);
    
    // Movement tracking
    @Query("SELECT hi FROM HubInventory hi WHERE hi.isActive = true AND " +
           "hi.lastMovementDate BETWEEN :startDate AND :endDate")
    List<HubInventory> findByLastMovementDateBetween(@Param("startDate") LocalDateTime startDate,
                                                    @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true AND " +
           "hi.lastMovementType = :movementType")
    List<HubInventory> findByHubAndLastMovementType(@Param("hub") Hub hub, 
                                                   @Param("movementType") HubInventory.MovementType movementType);
    
    // Top products by quantity
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true " +
           "ORDER BY hi.availableQuantity DESC")
    List<HubInventory> findTopProductsByQuantity(@Param("hub") Hub hub, Pageable pageable);
    
    // Oldest stock (FIFO)
    @Query("SELECT hi FROM HubInventory hi WHERE hi.hub = :hub AND hi.product = :product AND " +
           "hi.isActive = true AND hi.availableQuantity > 0 ORDER BY hi.arrivalDate ASC")
    List<HubInventory> findOldestStockByHubAndProduct(@Param("hub") Hub hub, 
                                                     @Param("product") Product product);
    
    // Batch tracking
    @Query("SELECT hi FROM HubInventory hi WHERE hi.batchNumber = :batchNumber AND hi.isActive = true")
    List<HubInventory> findByBatchNumber(@Param("batchNumber") String batchNumber);
    
    @Query("SELECT DISTINCT hi.batchNumber FROM HubInventory hi WHERE hi.hub = :hub AND hi.isActive = true")
    List<String> findDistinctBatchNumbersByHub(@Param("hub") Hub hub);
}