package Aamraj.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "stock_movements")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class StockMovement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hub_inventory_id", nullable = false)
    private HubInventory hubInventory;
    
    // Movement details
    @Column(nullable = false, unique = true)
    private String movementNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementType movementType;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementDirection direction;
    
    @Column(nullable = false)
    private Double quantity;
    
    @Column(nullable = false)
    private String unit;
    
    @Column(nullable = false)
    private Double unitPrice;
    
    @Column(nullable = false)
    private Double totalValue;
    
    // Before and after quantities
    @Column(nullable = false)
    private Double quantityBefore;
    
    @Column(nullable = false)
    private Double quantityAfter;
    
    // Reference information
    @Enumerated(EnumType.STRING)
    @Column
    private ReferenceType referenceType;
    
    @Column
    private String referenceNumber;
    
    @Column
    private Long referenceId;
    
    // Source and destination
    @Column
    private String sourceLocation;
    
    @Column
    private String destinationLocation;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_hub_id")
    private Hub sourceHub;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_hub_id")
    private Hub destinationHub;
    
    // Quality information
    @Enumerated(EnumType.STRING)
    @Column
    private QualityGrade qualityGrade;
    
    @Column
    private String batchNumber;
    
    @Column
    private String supplierName;
    
    // Status and tracking
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementStatus status;
    
    @Column(nullable = false)
    private LocalDateTime movementDate;
    
    @Column
    private LocalDateTime processedDate;
    
    @Column
    private LocalDateTime completedDate;
    
    // Staff information
    @Column(nullable = false)
    private String initiatedBy;
    
    @Column
    private String processedBy;
    
    @Column
    private String approvedBy;
    
    @Column
    private String verifiedBy;
    
    // Additional details
    @Column(length = 1000)
    private String notes;
    
    @Column(length = 500)
    private String reason;
    
    @Column
    private Boolean requiresApproval;
    
    @Column
    private Boolean isApproved;
    
    @Column
    private LocalDateTime approvedDate;
    
    // Cost tracking
    @Column
    private Double handlingCost;
    
    @Column
    private Double transportationCost;
    
    @Column
    private Double storageCost;
    
    @Column
    private Double totalCost;
    
    // Document references
    @Column
    private String invoiceNumber;
    
    @Column
    private String deliveryNoteNumber;
    
    @Column
    private String grnNumber; // Goods Receipt Note
    
    // Quality control
    @Column
    private Boolean requiresQualityCheck;
    
    @Column
    private Boolean qualityCheckCompleted;
    
    @Column
    private LocalDateTime qualityCheckDate;
    
    @Column
    private String qualityCheckBy;
    
    @Column
    private String qualityNotes;
    
    // Loss tracking
    @Column
    private Double lossQuantity;
    
    @Column
    private String lossReason;
    
    @Enumerated(EnumType.STRING)
    @Column
    private LossType lossType;
    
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
    public enum MovementType {
        INBOUND_RECEIPT,     // Receiving from supplier
        OUTBOUND_SALE,       // Sale to customer
        TRANSFER_OUT,        // Transfer to another hub
        TRANSFER_IN,         // Receive from another hub
        ADJUSTMENT_POSITIVE, // Inventory increase
        ADJUSTMENT_NEGATIVE, // Inventory decrease
        QUALITY_CONTROL,     // Quality control movement
        DAMAGE_WRITE_OFF,    // Damaged goods write-off
        EXPIRY_WRITE_OFF,    // Expired goods write-off
        RETURN_FROM_CUSTOMER,// Customer return
        RETURN_TO_SUPPLIER,  // Return to supplier
        PRODUCTION_INPUT,    // Used in production/packaging
        PRODUCTION_OUTPUT,   // Result of production/packaging
        SAMPLING,            // Quality sampling
        THEFT_LOSS,          // Theft/loss write-off
        PROMOTIONAL_USAGE    // Promotional/marketing usage
    }
    
    public enum MovementDirection {
        IN,    // Incoming stock
        OUT    // Outgoing stock
    }
    
    public enum MovementStatus {
        INITIATED,
        PENDING_APPROVAL,
        APPROVED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED,
        REJECTED,
        ON_HOLD
    }
    
    public enum QualityGrade {
        GRADE_A_PREMIUM,
        GRADE_A,
        GRADE_B_PLUS,
        GRADE_B,
        GRADE_C,
        REJECT
    }
    
    public enum LossType {
        DAMAGE,
        EXPIRY,
        THEFT,
        SPILLAGE,
        QUALITY_REJECTION,
        TRANSPORTATION_LOSS,
        HANDLING_DAMAGE,
        NATURAL_SHRINKAGE,
        UNKNOWN
    }
    
    public enum ReferenceType {
        ORDER,              // Customer order
        TRANSFER,           // Hub transfer
        ADJUSTMENT,         // Inventory adjustment
        SUPPLIER_DELIVERY,  // Supplier delivery
        CUSTOMER_RETURN,    // Customer return
        QUALITY_CONTROL,    // Quality control
        PRODUCTION,         // Production/processing
        MANUAL,             // Manual movement
        SYSTEM_GENERATED,   // System generated
        MAINTENANCE,        // Maintenance activity
        AUDIT,              // Audit adjustment
        PROMOTION,          // Promotional activity
        SAMPLING,           // Quality sampling
        WRITE_OFF           // Write-off
    }
    
    // Helper methods
    public boolean isInbound() {
        return direction == MovementDirection.IN;
    }
    
    public boolean isOutbound() {
        return direction == MovementDirection.OUT;
    }
    
    public boolean isCompleted() {
        return status == MovementStatus.COMPLETED;
    }
    
    public boolean isPending() {
        return status == MovementStatus.INITIATED || 
               status == MovementStatus.PENDING_APPROVAL || 
               status == MovementStatus.IN_PROGRESS;
    }
    
    public boolean requiresQualityVerification() {
        return requiresQualityCheck && !qualityCheckCompleted;
    }
    
    public Double getNetQuantity() {
        return quantity - (lossQuantity != null ? lossQuantity : 0.0);
    }
    
    public boolean hasLoss() {
        return lossQuantity != null && lossQuantity > 0;
    }
    
    public Double getLossPercentage() {
        if (quantity == 0) return 0.0;
        return ((lossQuantity != null ? lossQuantity : 0.0) / quantity) * 100;
    }
}