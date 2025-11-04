package com.aamraj.mango.customer.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO for Product information
 */
public class ProductDTO {
    
    private Long id;
    private String name;
    private String description;
    private String variety;
    private String origin;
    private BigDecimal price;
    private String unit;
    private Integer stockQuantity;
    private Integer minOrderQuantity;
    private Integer maxOrderQuantity;
    private BigDecimal weightPerUnit;
    private Boolean isPremium;
    private Boolean isOrganic;
    private Boolean isFeatured;
    private Boolean isAvailable;
    private String seasonStart;
    private String seasonEnd;
    private String ripenessLevel;
    private Integer shelfLifeDays;
    private List<String> imageUrls;
    private List<String> tags;
    private Integer caloriesPer100g;
    private String sugarContent;
    private String vitaminC;
    private Boolean inStock;
    private Boolean inSeason;
    
    // Constructors
    public ProductDTO() {}
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getVariety() {
        return variety;
    }
    
    public void setVariety(String variety) {
        this.variety = variety;
    }
    
    public String getOrigin() {
        return origin;
    }
    
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public String getUnit() {
        return unit;
    }
    
    public void setUnit(String unit) {
        this.unit = unit;
    }
    
    public Integer getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    public Integer getMinOrderQuantity() {
        return minOrderQuantity;
    }
    
    public void setMinOrderQuantity(Integer minOrderQuantity) {
        this.minOrderQuantity = minOrderQuantity;
    }
    
    public Integer getMaxOrderQuantity() {
        return maxOrderQuantity;
    }
    
    public void setMaxOrderQuantity(Integer maxOrderQuantity) {
        this.maxOrderQuantity = maxOrderQuantity;
    }
    
    public BigDecimal getWeightPerUnit() {
        return weightPerUnit;
    }
    
    public void setWeightPerUnit(BigDecimal weightPerUnit) {
        this.weightPerUnit = weightPerUnit;
    }
    
    public Boolean getIsPremium() {
        return isPremium;
    }
    
    public void setIsPremium(Boolean isPremium) {
        this.isPremium = isPremium;
    }
    
    public Boolean getIsOrganic() {
        return isOrganic;
    }
    
    public void setIsOrganic(Boolean isOrganic) {
        this.isOrganic = isOrganic;
    }
    
    public Boolean getIsFeatured() {
        return isFeatured;
    }
    
    public void setIsFeatured(Boolean isFeatured) {
        this.isFeatured = isFeatured;
    }
    
    public Boolean getIsAvailable() {
        return isAvailable;
    }
    
    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    public String getSeasonStart() {
        return seasonStart;
    }
    
    public void setSeasonStart(String seasonStart) {
        this.seasonStart = seasonStart;
    }
    
    public String getSeasonEnd() {
        return seasonEnd;
    }
    
    public void setSeasonEnd(String seasonEnd) {
        this.seasonEnd = seasonEnd;
    }
    
    public String getRipenessLevel() {
        return ripenessLevel;
    }
    
    public void setRipenessLevel(String ripenessLevel) {
        this.ripenessLevel = ripenessLevel;
    }
    
    public Integer getShelfLifeDays() {
        return shelfLifeDays;
    }
    
    public void setShelfLifeDays(Integer shelfLifeDays) {
        this.shelfLifeDays = shelfLifeDays;
    }
    
    public List<String> getImageUrls() {
        return imageUrls;
    }
    
    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }
    
    public List<String> getTags() {
        return tags;
    }
    
    public void setTags(List<String> tags) {
        this.tags = tags;
    }
    
    public Integer getCaloriesPer100g() {
        return caloriesPer100g;
    }
    
    public void setCaloriesPer100g(Integer caloriesPer100g) {
        this.caloriesPer100g = caloriesPer100g;
    }
    
    public String getSugarContent() {
        return sugarContent;
    }
    
    public void setSugarContent(String sugarContent) {
        this.sugarContent = sugarContent;
    }
    
    public String getVitaminC() {
        return vitaminC;
    }
    
    public void setVitaminC(String vitaminC) {
        this.vitaminC = vitaminC;
    }
    
    public Boolean getInStock() {
        return inStock;
    }
    
    public void setInStock(Boolean inStock) {
        this.inStock = inStock;
    }
    
    public Boolean getInSeason() {
        return inSeason;
    }
    
    public void setInSeason(Boolean inSeason) {
        this.inSeason = inSeason;
    }
}