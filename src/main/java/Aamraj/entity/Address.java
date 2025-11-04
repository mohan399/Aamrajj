package Aamraj.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {
    
    @NotBlank(message = "Address line 1 is required")
    @Size(max = 200, message = "Address line 1 must not exceed 200 characters")
    @Column(name = "address_line_1", nullable = false, length = 200)
    private String addressLine1;
    
    @Size(max = 200, message = "Address line 2 must not exceed 200 characters")
    @Column(name = "address_line_2", length = 200)
    private String addressLine2;
    
    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City must not exceed 100 characters")
    @Column(name = "city", nullable = false, length = 100)
    private String city;
    
    @NotBlank(message = "State is required")
    @Size(max = 100, message = "State must not exceed 100 characters")
    @Column(name = "state", nullable = false, length = 100)
    private String state;
    
    @NotBlank(message = "Pincode is required")
    @Size(max = 10, message = "Pincode must not exceed 10 characters")
    @Column(name = "pincode", nullable = false, length = 10)
    private String pincode;
    
    @NotBlank(message = "Country is required")
    @Size(max = 100, message = "Country must not exceed 100 characters")
    @Column(name = "country", nullable = false, length = 100)
    @Builder.Default
    private String country = "India";
    
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    @Digits(integer = 2, fraction = 8, message = "Latitude must have maximum 2 integer digits and 8 decimal places")
    @Column(name = "latitude", precision = 10, scale = 8)
    private java.math.BigDecimal latitude;
    
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    @Digits(integer = 3, fraction = 8, message = "Longitude must have maximum 3 integer digits and 8 decimal places")
    @Column(name = "longitude", precision = 11, scale = 8)
    private java.math.BigDecimal longitude;
    
    @Size(max = 100, message = "Landmark must not exceed 100 characters")
    @Column(name = "landmark", length = 100)
    private String landmark;
    
    @Size(max = 100, message = "Area must not exceed 100 characters")
    @Column(name = "area", length = 100)
    private String area;
    
    @Size(max = 100, message = "District must not exceed 100 characters")
    @Column(name = "district", length = 100)
    private String district;
    
    // Helper methods
    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();
        fullAddress.append(addressLine1);
        
        if (addressLine2 != null && !addressLine2.trim().isEmpty()) {
            fullAddress.append(", ").append(addressLine2);
        }
        
        if (landmark != null && !landmark.trim().isEmpty()) {
            fullAddress.append(", ").append(landmark);
        }
        
        if (area != null && !area.trim().isEmpty()) {
            fullAddress.append(", ").append(area);
        }
        
        fullAddress.append(", ").append(city);
        
        if (district != null && !district.trim().isEmpty() && !district.equals(city)) {
            fullAddress.append(", ").append(district);
        }
        
        fullAddress.append(", ").append(state);
        fullAddress.append(" - ").append(pincode);
        
        if (country != null) {
            fullAddress.append(", ").append(country);
        }
        
        return fullAddress.toString();
    }
    
    public String getDisplayAddress() {
        StringBuilder displayAddress = new StringBuilder();
        displayAddress.append(addressLine1);
        
        if (addressLine2 != null && !addressLine2.trim().isEmpty()) {
            displayAddress.append(", ").append(addressLine2);
        }
        
        displayAddress.append(", ").append(city);
        displayAddress.append(", ").append(state);
        displayAddress.append(" - ").append(pincode);
        
        return displayAddress.toString();
    }
    
    public Boolean hasCoordinates() {
        return latitude != null && longitude != null;
    }
    
    public String getCoordinatesString() {
        if (hasCoordinates()) {
            return latitude + "," + longitude;
        }
        return null;
    }
    
    public Boolean isInSameCity(Address other) {
        if (other == null) return false;
        return city != null && city.equalsIgnoreCase(other.getCity()) &&
               state != null && state.equalsIgnoreCase(other.getState());
    }
    
    public Boolean isInSameState(Address other) {
        if (other == null) return false;
        return state != null && state.equalsIgnoreCase(other.getState());
    }
    
    public Boolean isInSamePincode(Address other) {
        if (other == null) return false;
        return pincode != null && pincode.equals(other.getPincode());
    }
    
    public String getAreaCode() {
        if (pincode != null && pincode.length() >= 3) {
            return pincode.substring(0, 3);
        }
        return null;
    }
    
    public String getStateCode() {
        if (state != null) {
            // Return first 2 characters of state as code
            return state.length() >= 2 ? state.substring(0, 2).toUpperCase() : state.toUpperCase();
        }
        return null;
    }
    
    public Boolean isValid() {
        return addressLine1 != null && !addressLine1.trim().isEmpty() &&
               city != null && !city.trim().isEmpty() &&
               state != null && !state.trim().isEmpty() &&
               pincode != null && !pincode.trim().isEmpty() &&
               country != null && !country.trim().isEmpty();
    }
}