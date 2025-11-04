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
@Table(name = "hubs")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Hub {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String hubCode;
    
    @Column(nullable = false)
    private String hubName;
    
    @Column(nullable = false)
    private String description;
    
    @Embedded
    private Address address;
    
    @Column(nullable = false)
    private String contactEmail;
    
    @Column(nullable = false)
    private String contactPhone;
    
    @Column(nullable = false)
    private String managerName;
    
    @Column(nullable = false)
    private String managerEmail;
    
    @Column(nullable = false)
    private String managerPhone;
    
    @Column(nullable = false)
    private Double capacity; // Total storage capacity in tons
    
    @Column(nullable = false)
    private Double currentUtilization; // Current usage percentage
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HubStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HubType hubType;
    
    @Column(nullable = false)
    private Boolean isActive;
    
    // Operating hours
    @Column(nullable = false)
    private String operatingHoursStart; // Format: "HH:mm"
    
    @Column(nullable = false)
    private String operatingHoursEnd; // Format: "HH:mm"
    
    @ElementCollection
    @CollectionTable(name = "hub_operating_days", joinColumns = @JoinColumn(name = "hub_id"))
    @Column(name = "operating_day")
    @Enumerated(EnumType.STRING)
    private List<DayOfWeek> operatingDays;
    
    // Storage facilities
    @Column(nullable = false)
    private Boolean hasRefrigeration;
    
    @Column(nullable = false)
    private Boolean hasRipeningChamber;
    
    @Column(nullable = false)
    private Boolean hasPackagingFacility;
    
    @Column(nullable = false)
    private Boolean hasQualityTestingLab;
    
    // Service areas
    @ElementCollection
    @CollectionTable(name = "hub_service_areas", joinColumns = @JoinColumn(name = "hub_id"))
    @Column(name = "pincode")
    private List<String> serviceAreaPincodes;
    
    // Staff information
    @Column(nullable = false)
    private Integer totalStaff;
    
    @Column(nullable = false)
    private Integer qualityControlStaff;
    
    @Column(nullable = false)
    private Integer packagingStaff;
    
    @Column(nullable = false)
    private Integer deliveryStaff;
    
    // Performance metrics
    @Column(nullable = false)
    private Double averageProcessingTime; // In hours
    
    @Column(nullable = false)
    private Double qualityRating; // 1-5 scale
    
    @Column(nullable = false)
    private Double customerSatisfactionScore; // 1-100 scale
    
    // Financial information
    @Column(nullable = false)
    private Double monthlyOperatingCost;
    
    @Column(nullable = false)
    private Double monthlyRevenue;
    
    // Compliance and certifications
    @ElementCollection
    @CollectionTable(name = "hub_certifications", joinColumns = @JoinColumn(name = "hub_id"))
    @Column(name = "certification")
    private List<String> certifications; // FSSAI, ISO, etc.
    
    @Column
    private String fssaiLicenseNumber;
    
    @Column
    private LocalDateTime fssaiExpiryDate;
    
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
    @OneToMany(mappedBy = "hub", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HubInventory> inventoryItems;
    
    @OneToMany(mappedBy = "hub", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<StockMovement> stockMovements;
    
    @OneToMany(mappedBy = "sourceHub", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HubTransfer> outgoingTransfers;
    
    @OneToMany(mappedBy = "destinationHub", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HubTransfer> incomingTransfers;
    
    @OneToMany(mappedBy = "assignedHub", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> assignedOrders;
    
    // Enums
    public enum HubStatus {
        ACTIVE,
        INACTIVE,
        MAINTENANCE,
        TEMPORARILY_CLOSED,
        UNDER_RENOVATION
    }
    
    public enum HubType {
        MAIN_DISTRIBUTION_CENTER,
        REGIONAL_HUB,
        LOCAL_FULFILLMENT_CENTER,
        COLLECTION_POINT,
        QUALITY_CONTROL_CENTER
    }
    
    public enum DayOfWeek {
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY
    }
    
    // Helper methods
    public boolean isOperational() {
        return isActive && status == HubStatus.ACTIVE;
    }
    
    public boolean isWithinCapacity() {
        return currentUtilization < 100.0;
    }
    
    public double getAvailableCapacity() {
        return capacity * (100.0 - currentUtilization) / 100.0;
    }
    
    public boolean canServicePincode(String pincode) {
        return serviceAreaPincodes != null && serviceAreaPincodes.contains(pincode);
    }
}