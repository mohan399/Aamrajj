package Aamraj.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    @Column(unique = true, nullable = false, length = 100)
    private String email;
    
    @Size(max = 15, message = "Phone must not exceed 15 characters")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone format")
    @Column(unique = true, length = 15)
    private String phone;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Column(nullable = false)
    private String password;
    
    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String firstName;
    
    @Size(max = 50, message = "Last name must not exceed 50 characters")
    @Column(length = 50)
    private String lastName;
    
    @Size(max = 200, message = "Profile image URL must not exceed 200 characters")
    @Column(length = 200)
    private String profileImage;
    
    @Column
    @Builder.Default
    private Boolean isEmailVerified = false;
    
    @Column
    @Builder.Default
    private Boolean isPhoneVerified = false;
    
    @Column
    private LocalDateTime lastLogin;
    
    @Column
    private LocalDateTime passwordLastChanged;
    
    @Column
    @Builder.Default
    private Integer loginAttempts = 0;
    
    @Column
    private LocalDateTime lockedUntil;
    
    @Size(max = 500, message = "Bio must not exceed 500 characters")
    @Column(length = 500)
    private String bio;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private UserStatus status = UserStatus.ACTIVE;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private UserType userType = UserType.CUSTOMER;
    
    // Address information
    @Size(max = 200, message = "Address line 1 must not exceed 200 characters")
    @Column(length = 200)
    private String addressLine1;
    
    @Size(max = 200, message = "Address line 2 must not exceed 200 characters")
    @Column(length = 200)
    private String addressLine2;
    
    @Size(max = 100, message = "City must not exceed 100 characters")
    @Column(length = 100)
    private String city;
    
    @Size(max = 100, message = "State must not exceed 100 characters")
    @Column(length = 100)
    private String state;
    
    @Size(max = 10, message = "Pincode must not exceed 10 characters")
    @Column(length = 10)
    private String pincode;
    
    @Size(max = 100, message = "Country must not exceed 100 characters")
    @Column(length = 100)
    private String country;
    
    // Preferences
    @Column
    @Builder.Default
    private Boolean emailNotifications = true;
    
    @Column
    @Builder.Default
    private Boolean smsNotifications = true;
    
    @Column
    @Builder.Default
    private Boolean pushNotifications = true;
    
    @Size(max = 50, message = "Preferred language must not exceed 50 characters")
    @Column(length = 50)
    @Builder.Default
    private String preferredLanguage = "English";
    
    @Size(max = 50, message = "Timezone must not exceed 50 characters")
    @Column(length = 50)
    @Builder.Default
    private String timezone = "Asia/Kolkata";
    
    // Relationships
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Order> orders = new ArrayList<>();
    
    // Enums
    public enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED, DELETED, PENDING_VERIFICATION
    }
    
    public enum UserType {
        CUSTOMER, HUB_ADMIN, DELIVERY_PARTNER, SUPER_ADMIN, SUPPLIER
    }
    
    // Helper methods
    public String getFullName() {
        return firstName + (lastName != null ? " " + lastName : "");
    }
    
    public Boolean isAccountLocked() {
        return lockedUntil != null && lockedUntil.isAfter(LocalDateTime.now());
    }
    
    public Boolean isAccountActive() {
        return status == UserStatus.ACTIVE && !isAccountLocked();
    }
    
    public Boolean hasRole(String roleName) {
        return roles.stream().anyMatch(role -> role.getName().equals(roleName));
    }
    
    public Boolean isCustomer() {
        return userType == UserType.CUSTOMER;
    }
    
    public Boolean isHubAdmin() {
        return userType == UserType.HUB_ADMIN;
    }
    
    public Boolean isDeliveryPartner() {
        return userType == UserType.DELIVERY_PARTNER;
    }
    
    public Boolean isSuperAdmin() {
        return userType == UserType.SUPER_ADMIN;
    }
    
    public void incrementLoginAttempts() {
        this.loginAttempts++;
    }
    
    public void resetLoginAttempts() {
        this.loginAttempts = 0;
        this.lockedUntil = null;
    }
    
    public void lockAccount(int minutesToLock) {
        this.lockedUntil = LocalDateTime.now().plusMinutes(minutesToLock);
    }
    
    public void updateLastLogin() {
        this.lastLogin = LocalDateTime.now();
    }
    
    public void markEmailVerified() {
        this.isEmailVerified = true;
    }
    
    public void markPhoneVerified() {
        this.isPhoneVerified = true;
    }
    
    public String getDisplayName() {
        return getFullName();
    }
    
    public String getMaskedPhone() {
        if (phone != null && phone.length() > 4) {
            return phone.substring(0, 2) + "****" + phone.substring(phone.length() - 2);
        }
        return phone;
    }
    
    public String getMaskedEmail() {
        if (email != null && email.contains("@")) {
            String[] parts = email.split("@");
            String localPart = parts[0];
            String domainPart = parts[1];
            if (localPart.length() > 2) {
                return localPart.substring(0, 2) + "****@" + domainPart;
            }
        }
        return email;
    }
    
    @PrePersist
    protected void onCreate() {
        super.onCreate();
        if (passwordLastChanged == null) {
            passwordLastChanged = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        super.onUpdate();
    }
}