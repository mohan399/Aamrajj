package Aamraj.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "permissions")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Permission name is required")
    @Size(max = 100, message = "Permission name must not exceed 100 characters")
    @Column(unique = true, nullable = false, length = 100)
    private String name;
    
    @Size(max = 200, message = "Description must not exceed 200 characters")
    @Column(length = 200)
    private String description;
    
    @NotBlank(message = "Module is required")
    @Size(max = 50, message = "Module must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String module;
    
    @NotBlank(message = "Action is required")
    @Size(max = 50, message = "Action must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String action;
    
    @Size(max = 100, message = "Resource must not exceed 100 characters")
    @Column(length = 100)
    private String resource;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private PermissionStatus status = PermissionStatus.ACTIVE;
    
    @Column
    @Builder.Default
    private Boolean isSystemPermission = false;
    
    @Column
    @Builder.Default
    private Integer priority = 0;
    
    @Size(max = 100, message = "Category must not exceed 100 characters")
    @Column(length = 100)
    private String category;
    
    // Relationships
    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Role> roles = new HashSet<>();
    
    // Enums
    public enum PermissionStatus {
        ACTIVE, INACTIVE, DEPRECATED
    }
    
    // Common permission categories
    public static final String CATEGORY_USER_MANAGEMENT = "USER_MANAGEMENT";
    public static final String CATEGORY_PRODUCT_MANAGEMENT = "PRODUCT_MANAGEMENT";
    public static final String CATEGORY_ORDER_MANAGEMENT = "ORDER_MANAGEMENT";
    public static final String CATEGORY_HUB_MANAGEMENT = "HUB_MANAGEMENT";
    public static final String CATEGORY_INVENTORY_MANAGEMENT = "INVENTORY_MANAGEMENT";
    public static final String CATEGORY_DELIVERY_MANAGEMENT = "DELIVERY_MANAGEMENT";
    public static final String CATEGORY_REPORT_MANAGEMENT = "REPORT_MANAGEMENT";
    public static final String CATEGORY_SYSTEM_ADMINISTRATION = "SYSTEM_ADMINISTRATION";
    
    // Common actions
    public static final String ACTION_CREATE = "CREATE";
    public static final String ACTION_READ = "READ";
    public static final String ACTION_UPDATE = "UPDATE";
    public static final String ACTION_DELETE = "DELETE";
    public static final String ACTION_APPROVE = "APPROVE";
    public static final String ACTION_REJECT = "REJECT";
    public static final String ACTION_EXPORT = "EXPORT";
    public static final String ACTION_IMPORT = "IMPORT";
    
    // Helper methods
    public Boolean isActive() {
        return status == PermissionStatus.ACTIVE;
    }
    
    public String getFullName() {
        return module + ":" + action + (resource != null ? ":" + resource : "");
    }
    
    public Boolean belongsToCategory(String categoryName) {
        return category != null && category.equals(categoryName);
    }
    
    public Integer getRoleCount() {
        return roles != null ? roles.size() : 0;
    }
    
    public Boolean isCrudPermission() {
        return ACTION_CREATE.equals(action) || ACTION_READ.equals(action) || 
               ACTION_UPDATE.equals(action) || ACTION_DELETE.equals(action);
    }
    
    public Boolean isReadOnlyPermission() {
        return ACTION_READ.equals(action);
    }
    
    public Boolean isWritePermission() {
        return ACTION_CREATE.equals(action) || ACTION_UPDATE.equals(action) || ACTION_DELETE.equals(action);
    }
}