package Aamraj.repository;

import Aamraj.entity.Hub;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HubRepository extends JpaRepository<Hub, Long> {
    
    // Basic queries
    Optional<Hub> findByHubCode(String hubCode);
    
    List<Hub> findByIsActiveTrue();
    
    List<Hub> findByStatus(Hub.HubStatus status);
    
    List<Hub> findByHubType(Hub.HubType hubType);
    
    // Location-based queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND :pincode IN elements(h.serviceAreaPincodes)")
    List<Hub> findActiveHubsByServiceAreaPincode(@Param("pincode") String pincode);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.status = 'ACTIVE' " +
           "AND :pincode IN elements(h.serviceAreaPincodes)")
    List<Hub> findOperationalHubsByPincode(@Param("pincode") String pincode);
    
    // Capacity-based queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.currentUtilization < :maxUtilization")
    List<Hub> findHubsWithAvailableCapacity(@Param("maxUtilization") Double maxUtilization);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.status = 'ACTIVE' " +
           "AND (h.capacity * (100.0 - h.currentUtilization) / 100.0) >= :requiredCapacity")
    List<Hub> findHubsWithCapacityGreaterThan(@Param("requiredCapacity") Double requiredCapacity);
    
    // Performance-based queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.qualityRating >= :minRating")
    List<Hub> findHubsByMinimumQualityRating(@Param("minRating") Double minRating);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.customerSatisfactionScore >= :minScore")
    List<Hub> findHubsByMinimumSatisfactionScore(@Param("minScore") Double minScore);
    
    // Search queries
    @Query("SELECT h FROM Hub h WHERE " +
           "LOWER(h.hubName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(h.hubCode) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(h.address.city) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(h.address.state) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Hub> searchHubs(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Advanced filtering
    @Query("SELECT h FROM Hub h WHERE " +
           "(:hubType IS NULL OR h.hubType = :hubType) AND " +
           "(:status IS NULL OR h.status = :status) AND " +
           "(:isActive IS NULL OR h.isActive = :isActive) AND " +
           "(:hasRefrigeration IS NULL OR h.hasRefrigeration = :hasRefrigeration) AND " +
           "(:hasRipeningChamber IS NULL OR h.hasRipeningChamber = :hasRipeningChamber) AND " +
           "(:minCapacity IS NULL OR h.capacity >= :minCapacity) AND " +
           "(:maxUtilization IS NULL OR h.currentUtilization <= :maxUtilization)")
    Page<Hub> findHubsWithFilters(
            @Param("hubType") Hub.HubType hubType,
            @Param("status") Hub.HubStatus status,
            @Param("isActive") Boolean isActive,
            @Param("hasRefrigeration") Boolean hasRefrigeration,
            @Param("hasRipeningChamber") Boolean hasRipeningChamber,
            @Param("minCapacity") Double minCapacity,
            @Param("maxUtilization") Double maxUtilization,
            Pageable pageable);
    
    // Geographic queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND " +
           "h.address.state = :state AND h.status = 'ACTIVE'")
    List<Hub> findActiveHubsByState(@Param("state") String state);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND " +
           "h.address.city = :city AND h.status = 'ACTIVE'")
    List<Hub> findActiveHubsByCity(@Param("city") String city);
    
    // Distance-based queries (requires calculation)
    @Query(value = "SELECT * FROM hubs h WHERE h.is_active = true AND h.status = 'ACTIVE' AND " +
                   "(6371 * acos(cos(radians(:lat)) * cos(radians(h.latitude)) * " +
                   "cos(radians(h.longitude) - radians(:lng)) + " +
                   "sin(radians(:lat)) * sin(radians(h.latitude)))) <= :radiusKm " +
                   "ORDER BY (6371 * acos(cos(radians(:lat)) * cos(radians(h.latitude)) * " +
                   "cos(radians(h.longitude) - radians(:lng)) + " +
                   "sin(radians(:lat)) * sin(radians(h.latitude))))",
           nativeQuery = true)
    List<Hub> findHubsWithinRadius(@Param("lat") Double latitude, 
                                  @Param("lng") Double longitude, 
                                  @Param("radiusKm") Double radiusKm);
    
    // Operational queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.status = 'ACTIVE' AND " +
           "h.totalStaff >= :minStaff")
    List<Hub> findHubsWithMinimumStaff(@Param("minStaff") Integer minStaff);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND " +
           ":dayOfWeek IN elements(h.operatingDays)")
    List<Hub> findHubsOperatingOnDay(@Param("dayOfWeek") Hub.DayOfWeek dayOfWeek);
    
    // Statistics queries
    @Query("SELECT COUNT(h) FROM Hub h WHERE h.isActive = true")
    Long countActiveHubs();
    
    @Query("SELECT COUNT(h) FROM Hub h WHERE h.isActive = true AND h.status = 'ACTIVE'")
    Long countOperationalHubs();
    
    @Query("SELECT AVG(h.currentUtilization) FROM Hub h WHERE h.isActive = true")
    Double getAverageUtilization();
    
    @Query("SELECT AVG(h.qualityRating) FROM Hub h WHERE h.isActive = true")
    Double getAverageQualityRating();
    
    @Query("SELECT AVG(h.customerSatisfactionScore) FROM Hub h WHERE h.isActive = true")
    Double getAverageCustomerSatisfactionScore();
    
    // Hub type distribution
    @Query("SELECT h.hubType, COUNT(h) FROM Hub h WHERE h.isActive = true GROUP BY h.hubType")
    List<Object[]> getHubTypeDistribution();
    
    // Hub status distribution
    @Query("SELECT h.status, COUNT(h) FROM Hub h WHERE h.isActive = true GROUP BY h.status")
    List<Object[]> getHubStatusDistribution();
    
    // Performance metrics
    @Query("SELECT h FROM Hub h WHERE h.isActive = true ORDER BY h.customerSatisfactionScore DESC")
    List<Hub> findTopPerformingHubs(Pageable pageable);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true ORDER BY h.monthlyRevenue DESC")
    List<Hub> findHighestRevenueHubs(Pageable pageable);
    
    // Manager queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND " +
           "(LOWER(h.managerName) LIKE LOWER(CONCAT('%', :managerName, '%')) OR " +
           "LOWER(h.managerEmail) = LOWER(:managerEmail))")
    List<Hub> findByManager(@Param("managerName") String managerName, 
                           @Param("managerEmail") String managerEmail);
    
    // Capacity utilization alerts
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.currentUtilization > :alertThreshold")
    List<Hub> findHubsNearCapacity(@Param("alertThreshold") Double alertThreshold);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.currentUtilization < :minUtilization")
    List<Hub> findUnderutilizedHubs(@Param("minUtilization") Double minUtilization);
    
    // Certification queries
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND :certification IN elements(h.certifications)")
    List<Hub> findHubsByCertification(@Param("certification") String certification);
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND h.fssaiExpiryDate < CURRENT_DATE")
    List<Hub> findHubsWithExpiredFSSAI();
    
    @Query("SELECT h FROM Hub h WHERE h.isActive = true AND " +
           "h.fssaiExpiryDate BETWEEN CURRENT_DATE AND :expiryDate")
    List<Hub> findHubsWithFSSAIExpiringBefore(@Param("expiryDate") java.time.LocalDateTime expiryDate);
}