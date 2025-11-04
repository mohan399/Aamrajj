package Aamraj.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "hub_inventory")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class HubInventory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    // Stock quantities
    @Column(nullable = false)
    private Double availableQuantity; // Available for sale
    
    @Column(nullable = false)
    private Double reservedQuantity; // Reserved for orders
    
    @Column(nullable = false)
    private Double damagedQuantity; // Damaged/unsellable
    
    @Column(nullable = false)
    private Double inTransitQuantity; // Coming from suppliers
    
    @Column(nullable = false)
    private Double totalQuantity; // Total physical stock
    
    // Quality metrics
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QualityGrade qualityGrade;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RipenessLevel ripenessLevel;
    
    @Column(nullable = false)
    private Double qualityScore; // 1-10 scale
    
    // Storage information
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StorageType storageType;
    
    @Column(nullable = false)
    private String storageLocation; // Warehouse section/rack
    
    @Column(nullable = false)
    private Double storageTemperature; // In Celsius
    
    @Column(nullable = false)
    private Double storageHumidity; // Percentage
    
    // Batch information
    @Column(nullable = false, unique = true)
    private String batchNumber;
    
    @Column(nullable = false)
    private LocalDate harvestDate;
    
    @Column(nullable = false)
    private LocalDate arrivalDate;
    
    @Column(nullable = false)
    private LocalDate expiryDate;
    
    @Column(nullable = false)
    private Integer shelfLifeDays;
    
    // Supplier information
    @Column(nullable = false)
    private String supplierName;
    
    @Column(nullable = false)
    private String supplierCode;
    
    @Column(nullable = false)
    private String originFarm;
    
    @Column(nullable = false)
    private String originLocation;
    
    // Pricing information
    @Column(nullable = false)
    private Double purchasePrice; // Cost per unit
    
    @Column(nullable = false)
    private Double currentSellingPrice; // Current selling price
    
    @Column(nullable = false)
    private Double minimumSellingPrice; // Floor price
    
    // Movement tracking
    @Column(nullable = false)
    private Double lastMovementQuantity;
    
    @Column(nullable = false)
    private LocalDateTime lastMovementDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementType lastMovementType;
    
    // Alerts and thresholds
    @Column(nullable = false)
    private Double reorderLevel; // Minimum stock level
    
    @Column(nullable = false)
    private Double maximumStockLevel;
    
    @Column(nullable = false)
    private Boolean lowStockAlert;
    
    @Column(nullable = false)
    private Boolean expiryAlert;
    
    @Column(nullable = false)
    private Boolean qualityAlert;
    
    // Status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryStatus status;
    
    @Column(nullable = false)
    private Boolean isActive;
    
    // Quality control information
    @Column
    private LocalDateTime lastQualityCheckDate;
    
    @Column
    private String qualityCheckBy;
    
    @Column
    private String qualityNotes;
    
    @Column(nullable = false)
    private Boolean requiresQualityCheck;
    
    // Audit fields
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @Column(nullable = false)
    private String createdBy;
    
    @Column(nullable = false)
    private String lastModifiedBy;
    
    // Enums
    public enum QualityGrade {
        GRADE_A_PREMIUM,
        GRADE_A,
        GRADE_B_PLUS,
        GRADE_B,
        GRADE_C,
        REJECT
    }
    
    public enum RipenessLevel {
        RAW,
        QUARTER_RIPE,
        HALF_RIPE,
        THREE_QUARTER_RIPE,
        FULLY_RIPE,
        OVERRIPE
    }
    
    public enum StorageType {
        AMBIENT,
        REFRIGERATED,
        CONTROLLED_ATMOSPHERE,
        RIPENING_CHAMBER,
        FREEZER
    }
    
    public enum MovementType {
        INBOUND,
        OUTBOUND,
        ADJUSTMENT,
        TRANSFER,
        QUALITY_CONTROL,
        DAMAGE,
        EXPIRY
    }
    
    public enum InventoryStatus {
        AVAILABLE,
        RESERVED,
        IN_QUALITY_CHECK,
        QUARANTINED,
        DAMAGED,
        EXPIRED,
        TRANSFERRED
    }
    
    // Helper methods
    public Double getTotalAvailableQuantity() {
        return availableQuantity + inTransitQuantity;
    }
    
    public Double getUsableQuantity() {
        return totalQuantity - damagedQuantity;
    }
    
    public boolean isLowStock() {
        return availableQuantity <= reorderLevel;
    }
    
    public boolean isNearExpiry() {
        return expiryDate.isBefore(LocalDate.now().plusDays(3));
    }
    
    public boolean requiresQualityInspection() {
        return requiresQualityCheck || 
               lastQualityCheckDate == null || 
               lastQualityCheckDate.isBefore(LocalDateTime.now().minusDays(7));
    }
    
    public int getDaysUntilExpiry() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }
    
    public double getTurnoverRate() {
        if (totalQuantity == 0) return 0;
        return (reservedQuantity / totalQuantity) * 100;
    }
}