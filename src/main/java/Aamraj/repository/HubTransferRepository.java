package Aamraj.repository;

import Aamraj.entity.Hub;
import Aamraj.entity.HubTransfer;
import Aamraj.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface HubTransferRepository extends JpaRepository<HubTransfer, Long> {
    
    // Basic queries
    Optional<HubTransfer> findByTransferNumber(String transferNumber);
    
    List<HubTransfer> findBySourceHubOrderByCreatedAtDesc(Hub sourceHub);
    
    List<HubTransfer> findByDestinationHubOrderByCreatedAtDesc(Hub destinationHub);
    
    List<HubTransfer> findByInitiatedByOrderByCreatedAtDesc(User initiatedBy);
    
    List<HubTransfer> findByApprovedByOrderByCreatedAtDesc(User approvedBy);
    
    // Status-based queries
    List<HubTransfer> findByStatus(HubTransfer.TransferStatus status);
    
    List<HubTransfer> findBySourceHubAndStatus(Hub sourceHub, HubTransfer.TransferStatus status);
    
    List<HubTransfer> findByDestinationHubAndStatus(Hub destinationHub, HubTransfer.TransferStatus status);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status IN :statuses ORDER BY ht.createdAt DESC")
    List<HubTransfer> findByStatusIn(@Param("statuses") List<HubTransfer.TransferStatus> statuses);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.sourceHub = :hub AND ht.status IN :statuses " +
           "ORDER BY ht.createdAt DESC")
    List<HubTransfer> findBySourceHubAndStatusIn(@Param("hub") Hub hub, 
                                                 @Param("statuses") List<HubTransfer.TransferStatus> statuses);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.destinationHub = :hub AND ht.status IN :statuses " +
           "ORDER BY ht.createdAt DESC")
    List<HubTransfer> findByDestinationHubAndStatusIn(@Param("hub") Hub hub, 
                                                      @Param("statuses") List<HubTransfer.TransferStatus> statuses);
    
    // Hub involvement queries
    @Query("SELECT ht FROM HubTransfer ht WHERE (ht.sourceHub = :hub OR ht.destinationHub = :hub) " +
           "ORDER BY ht.createdAt DESC")
    List<HubTransfer> findByHubInvolved(@Param("hub") Hub hub);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE (ht.sourceHub = :hub OR ht.destinationHub = :hub) " +
           "AND ht.status = :status ORDER BY ht.createdAt DESC")
    List<HubTransfer> findByHubInvolvedAndStatus(@Param("hub") Hub hub, 
                                                @Param("status") HubTransfer.TransferStatus status);
    
    // Date range queries
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.sourceHub = :hub AND " +
           "ht.createdAt BETWEEN :startDate AND :endDate ORDER BY ht.createdAt DESC")
    List<HubTransfer> findBySourceHubAndDateRange(@Param("hub") Hub hub,
                                                  @Param("startDate") LocalDateTime startDate,
                                                  @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.destinationHub = :hub AND " +
           "ht.createdAt BETWEEN :startDate AND :endDate ORDER BY ht.createdAt DESC")
    List<HubTransfer> findByDestinationHubAndDateRange(@Param("hub") Hub hub,
                                                       @Param("startDate") LocalDateTime startDate,
                                                       @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.scheduledDate BETWEEN :startDate AND :endDate " +
           "ORDER BY ht.scheduledDate ASC")
    List<HubTransfer> findByScheduledDateBetween(@Param("startDate") LocalDateTime startDate,
                                                 @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.actualShipmentDate BETWEEN :startDate AND :endDate " +
           "ORDER BY ht.actualShipmentDate DESC")
    List<HubTransfer> findByActualShipmentDateBetween(@Param("startDate") LocalDateTime startDate,
                                                      @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.actualDeliveryDate BETWEEN :startDate AND :endDate " +
           "ORDER BY ht.actualDeliveryDate DESC")
    List<HubTransfer> findByActualDeliveryDateBetween(@Param("startDate") LocalDateTime startDate,
                                                      @Param("endDate") LocalDateTime endDate);
    
    // Priority and urgency queries
    List<HubTransfer> findByPriorityOrderByCreatedAtDesc(HubTransfer.Priority priority);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.priority IN :priorities ORDER BY ht.priority DESC, ht.createdAt ASC")
    List<HubTransfer> findByPriorityIn(@Param("priorities") List<HubTransfer.Priority> priorities);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.isUrgent = true AND ht.status IN :statuses " +
           "ORDER BY ht.scheduledDate ASC")
    List<HubTransfer> findUrgentTransfers(@Param("statuses") List<HubTransfer.TransferStatus> statuses);
    
    // Search and filter queries
    @Query("SELECT ht FROM HubTransfer ht WHERE " +
           "(LOWER(ht.transferNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(ht.sourceHub.hubName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(ht.destinationHub.hubName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(ht.notes) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
           "ORDER BY ht.createdAt DESC")
    Page<HubTransfer> searchTransfers(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Advanced filtering
    @Query("SELECT ht FROM HubTransfer ht WHERE " +
           "(:sourceHub IS NULL OR ht.sourceHub = :sourceHub) AND " +
           "(:destinationHub IS NULL OR ht.destinationHub = :destinationHub) AND " +
           "(:status IS NULL OR ht.status = :status) AND " +
           "(:priority IS NULL OR ht.priority = :priority) AND " +
           "(:isUrgent IS NULL OR ht.isUrgent = :isUrgent) AND " +
           "(:startDate IS NULL OR ht.createdAt >= :startDate) AND " +
           "(:endDate IS NULL OR ht.createdAt <= :endDate) " +
           "ORDER BY ht.createdAt DESC")
    Page<HubTransfer> findTransfersWithFilters(
            @Param("sourceHub") Hub sourceHub,
            @Param("destinationHub") Hub destinationHub,
            @Param("status") HubTransfer.TransferStatus status,
            @Param("priority") HubTransfer.Priority priority,
            @Param("isUrgent") Boolean isUrgent,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable);
    
    // Pending actions queries
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status = 'PENDING_APPROVAL' " +
           "ORDER BY ht.priority DESC, ht.createdAt ASC")
    List<HubTransfer> findPendingApproval();
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status = 'APPROVED' AND ht.actualShipmentDate IS NULL " +
           "ORDER BY ht.scheduledDate ASC")
    List<HubTransfer> findPendingShipment();
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status = 'IN_TRANSIT' " +
           "ORDER BY ht.estimatedDeliveryDate ASC")
    List<HubTransfer> findInTransit();
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status = 'DELIVERED' AND ht.isReceived = false " +
           "ORDER BY ht.actualDeliveryDate ASC")
    List<HubTransfer> findPendingReceival();
    
    // Overdue transfers
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status IN ('APPROVED', 'IN_TRANSIT') AND " +
           "ht.scheduledDate < :currentDate ORDER BY ht.scheduledDate ASC")
    List<HubTransfer> findOverdueTransfers(@Param("currentDate") LocalDateTime currentDate);
    
    @Query("SELECT ht FROM HubTransfer ht WHERE ht.status = 'IN_TRANSIT' AND " +
           "ht.estimatedDeliveryDate < :currentDate ORDER BY ht.estimatedDeliveryDate ASC")
    List<HubTransfer> findOverdueDeliveries(@Param("currentDate") LocalDateTime currentDate);
    
    // Statistics queries
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.sourceHub = :hub")
    Long countTransfersFromHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.destinationHub = :hub")
    Long countTransfersToHub(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.sourceHub = :hub AND ht.status = :status")
    Long countTransfersFromHubByStatus(@Param("hub") Hub hub, 
                                      @Param("status") HubTransfer.TransferStatus status);
    
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.destinationHub = :hub AND ht.status = :status")
    Long countTransfersToHubByStatus(@Param("hub") Hub hub, 
                                    @Param("status") HubTransfer.TransferStatus status);
    
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.sourceHub = :hub AND " +
           "ht.createdAt BETWEEN :startDate AND :endDate")
    Long countTransfersFromHubInDateRange(@Param("hub") Hub hub,
                                         @Param("startDate") LocalDateTime startDate,
                                         @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(ht) FROM HubTransfer ht WHERE ht.destinationHub = :hub AND " +
           "ht.createdAt BETWEEN :startDate AND :endDate")
    Long countTransfersToHubInDateRange(@Param("hub") Hub hub,
                                       @Param("startDate") LocalDateTime startDate,
                                       @Param("endDate") LocalDateTime endDate);
    
    // Performance metrics
    @Query("SELECT AVG(EXTRACT(EPOCH FROM (ht.actualDeliveryDate - ht.actualShipmentDate))/3600) " +
           "FROM HubTransfer ht WHERE ht.sourceHub = :hub AND ht.status = 'COMPLETED' AND " +
           "ht.actualShipmentDate IS NOT NULL AND ht.actualDeliveryDate IS NOT NULL")
    Double getAverageDeliveryTimeHours(@Param("hub") Hub hub);
    
    @Query("SELECT COUNT(ht) * 100.0 / (SELECT COUNT(ht2) FROM HubTransfer ht2 WHERE ht2.sourceHub = :hub) " +
           "FROM HubTransfer ht WHERE ht.sourceHub = :hub AND " +
           "ht.actualDeliveryDate <= ht.estimatedDeliveryDate")
    Double getOnTimeDeliveryPercentage(@Param("hub") Hub hub);
    
    // Hub network analysis
    @Query("SELECT ht.destinationHub, COUNT(ht) as transferCount FROM HubTransfer ht " +
           "WHERE ht.sourceHub = :hub GROUP BY ht.destinationHub ORDER BY transferCount DESC")
    List<Object[]> getTopDestinationHubs(@Param("hub") Hub hub, Pageable pageable);
    
    @Query("SELECT ht.sourceHub, COUNT(ht) as transferCount FROM HubTransfer ht " +
           "WHERE ht.destinationHub = :hub GROUP BY ht.sourceHub ORDER BY transferCount DESC")
    List<Object[]> getTopSourceHubs(@Param("hub") Hub hub, Pageable pageable);
    
    // Daily/Weekly/Monthly summaries
    @Query("SELECT DATE(ht.createdAt) as transferDate, COUNT(ht) as transferCount, " +
           "SUM(ht.totalItems) as totalItems FROM HubTransfer ht " +
           "WHERE ht.sourceHub = :hub AND ht.createdAt BETWEEN :startDate AND :endDate " +
           "GROUP BY DATE(ht.createdAt) ORDER BY transferDate DESC")
    List<Object[]> getDailyTransferSummary(@Param("hub") Hub hub,
                                          @Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate);
    
    // Recent activity
    @Query("SELECT ht FROM HubTransfer ht WHERE (ht.sourceHub = :hub OR ht.destinationHub = :hub) " +
           "AND ht.updatedAt >= :since ORDER BY ht.updatedAt DESC")
    List<HubTransfer> findRecentActivity(@Param("hub") Hub hub, 
                                        @Param("since") LocalDateTime since,
                                        Pageable pageable);
    
    // Transfer routes analysis
    @Query("SELECT CONCAT(ht.sourceHub.hubCode, '-', ht.destinationHub.hubCode) as route, " +
           "COUNT(ht) as transferCount, AVG(ht.totalItems) as avgItems " +
           "FROM HubTransfer ht WHERE ht.createdAt BETWEEN :startDate AND :endDate " +
           "GROUP BY ht.sourceHub.id, ht.destinationHub.id, ht.sourceHub.hubCode, ht.destinationHub.hubCode " +
           "ORDER BY transferCount DESC")
    List<Object[]> getTransferRouteAnalysis(@Param("startDate") LocalDateTime startDate,
                                           @Param("endDate") LocalDateTime endDate);
    
    // Transfer completion trends
    @Query("SELECT ht.status, COUNT(ht) as count FROM HubTransfer ht " +
           "WHERE ht.createdAt BETWEEN :startDate AND :endDate " +
           "GROUP BY ht.status ORDER BY count DESC")
    List<Object[]> getTransferStatusDistribution(@Param("startDate") LocalDateTime startDate,
                                                 @Param("endDate") LocalDateTime endDate);
}