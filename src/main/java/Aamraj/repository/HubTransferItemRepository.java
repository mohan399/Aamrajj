package Aamraj.repository;

import Aamraj.entity.Hub;
import Aamraj.entity.HubTransfer;
import Aamraj.entity.HubTransferItem;
import Aamraj.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HubTransferItemRepository extends JpaRepository<HubTransferItem, Long> {
    
    // Basic queries
    List<HubTransferItem> findByHubTransfer(HubTransfer hubTransfer);
    
    List<HubTransferItem> findByHubTransferOrderByCreatedAtAsc(HubTransfer hubTransfer);
    
    List<HubTransferItem> findByProduct(Product product);
    
    List<HubTransferItem> findByHubTransferAndProduct(HubTransfer hubTransfer, Product product);
    
    List<HubTransferItem> findByBatchNumber(String batchNumber);
    
    List<HubTransferItem> findByHubTransferAndBatchNumber(HubTransfer hubTransfer, String batchNumber);
    
    // Status-based queries
    List<HubTransferItem> findByStatus(HubTransferItem.ItemStatus status);
    
    List<HubTransferItem> findByHubTransferAndStatus(HubTransfer hubTransfer, HubTransferItem.ItemStatus status);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.status IN :statuses ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findByHubTransferAndStatusIn(@Param("hubTransfer") HubTransfer hubTransfer,
                                                       @Param("statuses") List<HubTransferItem.ItemStatus> statuses);
    
    // Quality-based queries
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.qualityGrade = :qualityGrade ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findByHubTransferAndQualityGrade(@Param("hubTransfer") HubTransfer hubTransfer,
                                                          @Param("qualityGrade") HubTransferItem.QualityGrade qualityGrade);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.qualityGrade = :qualityGrade " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByQualityGrade(@Param("qualityGrade") HubTransferItem.QualityGrade qualityGrade);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.qualityAlert = true ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findItemsWithQualityAlert(@Param("hubTransfer") HubTransfer hubTransfer);
    
    // Discrepancy tracking
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.hasDiscrepancy = true ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findItemsWithDiscrepancy(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hasDiscrepancy = true " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findAllItemsWithDiscrepancy();
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.quantityShipped != hti.quantityReceived ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findQuantityDiscrepancies(@Param("hubTransfer") HubTransfer hubTransfer);
    
    // Hub-based queries
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer.sourceHub = :hub " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findBySourceHub(@Param("hub") Hub hub);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer.destinationHub = :hub " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByDestinationHub(@Param("hub") Hub hub);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE " +
           "(hti.hubTransfer.sourceHub = :hub OR hti.hubTransfer.destinationHub = :hub) " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByHubInvolved(@Param("hub") Hub hub);
    
    // Product analysis
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.product = :product AND " +
           "hti.hubTransfer.sourceHub = :hub ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByProductAndSourceHub(@Param("product") Product product, @Param("hub") Hub hub);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.product = :product AND " +
           "hti.hubTransfer.destinationHub = :hub ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByProductAndDestinationHub(@Param("product") Product product, @Param("hub") Hub hub);
    
    // Search functionality
    @Query("SELECT hti FROM HubTransferItem hti JOIN hti.product p WHERE hti.hubTransfer = :hubTransfer AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.variety) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(hti.batchNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(hti.notes) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
           "ORDER BY hti.createdAt ASC")
    Page<HubTransferItem> searchItemsByTransfer(@Param("hubTransfer") HubTransfer hubTransfer,
                                               @Param("searchTerm") String searchTerm,
                                               Pageable pageable);
    
    // Statistics queries
    @Query("SELECT COUNT(hti) FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer")
    Long countItemsByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT SUM(hti.quantityShipped) FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer")
    Double getTotalQuantityShippedByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT SUM(hti.quantityReceived) FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer")
    Double getTotalQuantityReceivedByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT SUM(hti.quantityShipped) FROM HubTransferItem hti WHERE hti.product = :product")
    Double getTotalQuantityShippedByProduct(@Param("product") Product product);
    
    @Query("SELECT SUM(hti.quantityReceived) FROM HubTransferItem hti WHERE hti.product = :product")
    Double getTotalQuantityReceivedByProduct(@Param("product") Product product);
    
    @Query("SELECT COUNT(hti) FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.hasDiscrepancy = true")
    Long countDiscrepanciesByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT COUNT(hti) FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.qualityAlert = true")
    Long countQualityAlertsByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    // Value calculations
    @Query("SELECT SUM(hti.quantityShipped * hti.unitPrice) FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer = :hubTransfer")
    Double getTotalValueByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT SUM(hti.quantityShipped * hti.unitPrice) FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.sourceHub = :hub")
    Double getTotalValueFromHub(@Param("hub") Hub hub);
    
    @Query("SELECT SUM(hti.quantityReceived * hti.unitPrice) FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.destinationHub = :hub")
    Double getTotalValueToHub(@Param("hub") Hub hub);
    
    // Top products analysis
    @Query("SELECT hti.product, SUM(hti.quantityShipped) as totalQuantity FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.sourceHub = :hub " +
           "GROUP BY hti.product ORDER BY totalQuantity DESC")
    List<Object[]> findTopProductsByQuantityFromHub(@Param("hub") Hub hub, Pageable pageable);
    
    @Query("SELECT hti.product, SUM(hti.quantityReceived) as totalQuantity FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.destinationHub = :hub " +
           "GROUP BY hti.product ORDER BY totalQuantity DESC")
    List<Object[]> findTopProductsByQuantityToHub(@Param("hub") Hub hub, Pageable pageable);
    
    @Query("SELECT hti.product, COUNT(hti) as transferCount FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.sourceHub = :hub " +
           "GROUP BY hti.product ORDER BY transferCount DESC")
    List<Object[]> findTopProductsByFrequencyFromHub(@Param("hub") Hub hub, Pageable pageable);
    
    // Quality grade distribution
    @Query("SELECT hti.qualityGrade, COUNT(hti) as count FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer = :hubTransfer " +
           "GROUP BY hti.qualityGrade ORDER BY count DESC")
    List<Object[]> getQualityGradeDistribution(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT hti.qualityGrade, COUNT(hti) as count FROM HubTransferItem hti " +
           "WHERE hti.hubTransfer.sourceHub = :hub " +
           "GROUP BY hti.qualityGrade ORDER BY count DESC")
    List<Object[]> getQualityGradeDistributionByHub(@Param("hub") Hub hub);
    
    // Batch tracking
    @Query("SELECT DISTINCT hti.batchNumber FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer " +
           "ORDER BY hti.batchNumber")
    List<String> findDistinctBatchNumbersByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.batchNumber = :batchNumber " +
           "ORDER BY hti.createdAt DESC")
    List<HubTransferItem> findByBatchNumberOrderByCreatedAtDesc(@Param("batchNumber") String batchNumber);
    
    // Transfer completion status
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND " +
           "hti.status != 'COMPLETED' ORDER BY hti.createdAt ASC")
    List<HubTransferItem> findIncompleteItemsByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    @Query("SELECT COUNT(hti) * 100.0 / (SELECT COUNT(hti2) FROM HubTransferItem hti2 WHERE hti2.hubTransfer = :hubTransfer) " +
           "FROM HubTransferItem hti WHERE hti.hubTransfer = :hubTransfer AND hti.status = 'COMPLETED'")
    Double getCompletionPercentageByTransfer(@Param("hubTransfer") HubTransfer hubTransfer);
    
    // Recent items
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer.sourceHub = :hub " +
           "ORDER BY hti.updatedAt DESC")
    List<HubTransferItem> findRecentItemsFromHub(@Param("hub") Hub hub, Pageable pageable);
    
    @Query("SELECT hti FROM HubTransferItem hti WHERE hti.hubTransfer.destinationHub = :hub " +
           "ORDER BY hti.updatedAt DESC")
    List<HubTransferItem> findRecentItemsToHub(@Param("hub") Hub hub, Pageable pageable);
}