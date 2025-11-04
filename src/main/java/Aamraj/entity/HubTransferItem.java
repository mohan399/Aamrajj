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
@Table(name = "hub_transfer_items")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class HubTransferItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hub_transfer_id", nullable = false)
    private HubTransfer hubTransfer;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_inventory_id", nullable = false)
    private HubInventory sourceInventory;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_inventory_id")
    private HubInventory destinationInventory;
    
    // Quantity details
    @Column(nullable = false)
    private Double requestedQuantity;
    
    @Column(nullable = false)
    private Double approvedQuantity;
    
    @Column
    private Double dispatchedQuantity;
    
    @Column
    private Double receivedQuantity;
    
    @Column
    private Double acceptedQuantity;
    
    @Column
    private Double rejectedQuantity;
    
    @Column
    private Double damagedQuantity;
    
    @Column(nullable = false)
    private String unit;
    
    // Pricing information
    @Column(nullable = false)
    private Double unitPrice;
    
    @Column(nullable = false)
    private Double totalValue;
    
    @Column
    private Double actualValue; // Based on received quantity
    
    // Quality information
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QualityGrade requestedQualityGrade;
    
    @Enumerated(EnumType.STRING)
    @Column
    private QualityGrade receivedQualityGrade;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RipenessLevel requestedRipenessLevel;
    
    @Enumerated(EnumType.STRING)
    @Column
    private RipenessLevel receivedRipenessLevel;
    
    // Batch and tracking
    @Column(nullable = false)
    private String sourceBatchNumber;
    
    @Column
    private String destinationBatchNumber;
    
    @Column
    private LocalDate expiryDate;
    
    @Column
    private LocalDate harvestDate;
    
    // Status tracking
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemStatus status;
    
    @Column
    private String statusNotes;
    
    // Storage requirements
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StorageRequirement storageRequirement;
    
    @Column
    private Double requiredTemperature;
    
    @Column
    private Double requiredHumidity;
    
    @Column(nullable = false)
    private Boolean requiresSpecialHandling;
    
    @Column
    private String specialHandlingInstructions;
    
    // Quality control
    @Column(nullable = false)
    private Boolean requiresQualityCheck;
    
    @Column
    private Boolean qualityCheckCompleted;
    
    @Column
    private LocalDateTime qualityCheckDate;
    
    @Column
    private String qualityCheckBy;
    
    @Column
    private String qualityNotes;
    
    @Column
    private Double qualityScore; // 1-10 scale
    
    // Damage and loss tracking
    @Column
    private String damageReason;
    
    @Enumerated(EnumType.STRING)
    @Column
    private DamageType damageType;
    
    @Column
    private String rejectionReason;
    
    @Column
    private Boolean isReplacementRequired;
    
    @Column
    private Boolean replacementProvided;
    
    // Packaging information
    @Column(nullable = false)
    private String packagingType;
    
    @Column(nullable = false)
    private Integer numberOfPackages;
    
    @Column
    private Double packageWeight;
    
    @Column
    private String packageDimensions;
    
    // Handling instructions
    @Column(length = 500)
    private String handlingInstructions;
    
    @Column(length = 500)
    private String dispatchNotes;
    
    @Column(length = 500)
    private String receivingNotes;
    
    @Column(length = 500)
    private String remarks;
    
    // Cost allocation
    @Column
    private Double itemHandlingCost;
    
    @Column
    private Double itemTransportCost;
    
    @Column
    private Double itemStorageCost;
    
    @Column
    private Double totalItemCost;
    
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
    
    public enum ItemStatus {
        REQUESTED,
        APPROVED,
        RESERVED,
        DISPATCHED,
        IN_TRANSIT,
        RECEIVED,
        QUALITY_CHECKED,
        ACCEPTED,
        REJECTED,
        PARTIALLY_ACCEPTED,
        DAMAGED,
        COMPLETED
    }
    
    public enum StorageRequirement {
        AMBIENT,
        REFRIGERATED,
        CONTROLLED_ATMOSPHERE,
        FROZEN,
        RIPENING_CHAMBER,
        SPECIAL_STORAGE
    }
    
    public enum DamageType {
        PHYSICAL_DAMAGE,
        TEMPERATURE_DAMAGE,
        MOISTURE_DAMAGE,
        PEST_DAMAGE,
        CONTAMINATION,
        OVERRIPENING,
        BRUISING,
        PACKAGING_DAMAGE,
        HANDLING_DAMAGE,
        TRANSIT_DAMAGE
    }
    
    // Helper methods
    public Double getVarianceQuantity() {
        if (dispatchedQuantity == null || receivedQuantity == null) {
            return 0.0;
        }
        return dispatchedQuantity - receivedQuantity;
    }
    
    public Double getVariancePercentage() {
        if (dispatchedQuantity == null || dispatchedQuantity == 0) {
            return 0.0;
        }
        return (getVarianceQuantity() / dispatchedQuantity) * 100;
    }
    
    public boolean hasVariance() {
        return Math.abs(getVarianceQuantity()) > 0.01; // Allow for small rounding differences
    }
    
    public boolean hasDamage() {
        return damagedQuantity != null && damagedQuantity > 0;
    }
    
    public boolean hasRejection() {
        return rejectedQuantity != null && rejectedQuantity > 0;
    }
    
    public boolean isQualityAcceptable() {
        return qualityScore != null && qualityScore >= 7.0;
    }
    
    public boolean requiresQualityVerification() {
        return requiresQualityCheck && !qualityCheckCompleted;
    }
    
    public Double getAcceptanceRate() {
        if (receivedQuantity == null || receivedQuantity == 0) {
            return 0.0;
        }
        Double accepted = acceptedQuantity != null ? acceptedQuantity : 0.0;
        return (accepted / receivedQuantity) * 100;
    }
    
    public boolean isCompleted() {
        return status == ItemStatus.COMPLETED || status == ItemStatus.ACCEPTED;
    }
    
    public boolean needsReplacement() {
        return isReplacementRequired && !replacementProvided;
    }
}