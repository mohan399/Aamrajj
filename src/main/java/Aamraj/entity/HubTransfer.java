package Aamraj.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "hub_transfers")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class HubTransfer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String transferNumber;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_hub_id", nullable = false)
    private Hub sourceHub;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_hub_id", nullable = false)
    private Hub destinationHub;
    
    // Transfer details
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferType transferType;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;
    
    @Column(nullable = false)
    private LocalDateTime requestedDate;
    
    @Column
    private LocalDateTime scheduledDate;
    
    @Column
    private LocalDateTime dispatchDate;
    
    @Column
    private LocalDateTime deliveryDate;
    
    @Column
    private LocalDateTime completedDate;
    
    // Quantities and values
    @Column(nullable = false)
    private Integer totalItems;
    
    @Column(nullable = false)
    private Double totalQuantity;
    
    @Column(nullable = false)
    private Double totalValue;
    
    @Column
    private Double actualQuantityReceived;
    
    @Column
    private Double damagedQuantity;
    
    @Column
    private Double shortageQuantity;
    
    // Staff assignments
    @Column(nullable = false)
    private String requestedBy;
    
    @Column
    private String approvedBy;
    
    @Column
    private String dispatchedBy;
    
    @Column
    private String receivedBy;
    
    @Column
    private String verifiedBy;
    
    // Transport information
    @Column
    private String vehicleNumber;
    
    @Column
    private String driverName;
    
    @Column
    private String driverPhone;
    
    @Enumerated(EnumType.STRING)
    @Column
    private TransportMode transportMode;
    
    @Column
    private Double estimatedDistance;
    
    @Column
    private Double actualDistance;
    
    @Column
    private Double transportationCost;
    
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
    
    // Temperature monitoring
    @Column
    private Boolean requiresTemperatureControl;
    
    @Column
    private Double minimumTemperature;
    
    @Column
    private Double maximumTemperature;
    
    @Column
    private String temperatureLog;
    
    // Documentation
    @Column
    private String dispatchNoteNumber;
    
    @Column
    private String invoiceNumber;
    
    @Column
    private String receivingNoteNumber;
    
    @ElementCollection
    @CollectionTable(name = "transfer_documents", joinColumns = @JoinColumn(name = "transfer_id"))
    @Column(name = "document_url")
    private List<String> documentUrls;
    
    // Notes and comments
    @Column(length = 1000)
    private String requestNotes;
    
    @Column(length = 1000)
    private String dispatchNotes;
    
    @Column(length = 1000)
    private String deliveryNotes;
    
    @Column(length = 1000)
    private String remarks;
    
    // Approval workflow
    @Column(nullable = false)
    private Boolean requiresApproval;
    
    @Column
    private Boolean isApproved;
    
    @Column
    private LocalDateTime approvedDate;
    
    @Column
    private String approvalNotes;
    
    // Cost tracking
    @Column
    private Double handlingCost;
    
    @Column
    private Double packagingCost;
    
    @Column
    private Double insuranceCost;
    
    @Column
    private Double totalCost;
    
    // Performance metrics
    @Column
    private Double deliveryTime; // Hours from dispatch to delivery
    
    @Column
    private Double processingTime; // Hours from request to dispatch
    
    @Column
    private Boolean onTimeDelivery;
    
    @Column
    private Boolean damageOccurred;
    
    @Column
    private Boolean shortageOccurred;
    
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
    
    // Relationships
    @OneToMany(mappedBy = "hubTransfer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HubTransferItem> transferItems;
    
    // Enums
    public enum TransferType {
        STOCK_REPLENISHMENT,    // Regular stock replenishment
        EMERGENCY_TRANSFER,     // Emergency stock transfer
        REBALANCING,           // Load balancing between hubs
        QUALITY_ISSUE,         // Due to quality problems
        EXPIRY_PREVENTION,     // To prevent expiry
        CUSTOMER_REQUEST,      // Specific customer requirement
        SEASONAL_REDISTRIBUTION, // Seasonal demand adjustment
        MAINTENANCE_RELOCATION,  // Due to maintenance
        CONSOLIDATION,         // Consolidating stock
        RETURN_TRANSFER        // Return transfer
    }
    
    public enum TransferStatus {
        REQUESTED,
        PENDING_APPROVAL,
        APPROVED,
        SCHEDULED,
        DISPATCHED,
        IN_TRANSIT,
        DELIVERED,
        RECEIVED,
        VERIFIED,
        COMPLETED,
        CANCELLED,
        REJECTED,
        ON_HOLD,
        PARTIALLY_RECEIVED
    }
    
    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        URGENT,
        CRITICAL
    }
    
    public enum TransportMode {
        TRUCK,
        VAN,
        BIKE,
        TRAIN,
        AIR,
        SHIP,
        PIPELINE,
        INTERNAL_MOVEMENT
    }
    
    // Helper methods
    public boolean isCompleted() {
        return status == TransferStatus.COMPLETED;
    }
    
    public boolean isPending() {
        return status == TransferStatus.REQUESTED || 
               status == TransferStatus.PENDING_APPROVAL || 
               status == TransferStatus.APPROVED || 
               status == TransferStatus.SCHEDULED;
    }
    
    public boolean isInProgress() {
        return status == TransferStatus.DISPATCHED || 
               status == TransferStatus.IN_TRANSIT || 
               status == TransferStatus.DELIVERED;
    }
    
    public Double getDeliveryEfficiency() {
        if (totalQuantity == 0) return 0.0;
        Double receivedQuantity = actualQuantityReceived != null ? actualQuantityReceived : 0.0;
        return (receivedQuantity / totalQuantity) * 100;
    }
    
    public Double getDamagePercentage() {
        if (totalQuantity == 0) return 0.0;
        Double damaged = damagedQuantity != null ? damagedQuantity : 0.0;
        return (damaged / totalQuantity) * 100;
    }
    
    public boolean hasQualityIssues() {
        return damageOccurred || shortageOccurred || 
               (qualityScore != null && qualityScore < 7.0);
    }
    
    public boolean requiresQualityVerification() {
        return requiresQualityCheck && !qualityCheckCompleted;
    }
    
    public boolean isHighPriority() {
        return priority == Priority.HIGH || 
               priority == Priority.URGENT || 
               priority == Priority.CRITICAL;
    }
}