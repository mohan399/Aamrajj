package com.aamraj.mango.customer.entity;

import com.aamraj.mango.common.entity.BaseEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Product Entity for Mango varieties and related products
 */
@Entity
@Table(name = "products")
public class Product extends BaseEntity {
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "variety")
    private String variety; // Alphonso, Kesar, Dasheri, etc.
    
    @Column(name = "origin")
    private String origin; // Farm location/region
    
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(name = "unit") 
    private String unit = "kg"; // kg, piece, box
    
    @Column(name = "stock_quantity")
    private Integer stockQuantity = 0;
    
    @Column(name = "min_order_quantity")
    private Integer minOrderQuantity = 1;
    
    @Column(name = "max_order_quantity")
    private Integer maxOrderQuantity = 100;
    
    @Column(name = "weight_per_unit", precision = 5, scale = 2)
    private BigDecimal weightPerUnit; // Weight in kg
    
    @Column(name = "is_premium")
    private Boolean isPremium = false;
    
    @Column(name = "is_organic")
    private Boolean isOrganic = false;
    
    @Column(name = "is_featured")
    private Boolean isFeatured = false;
    
    @Column(name = "is_available")
    private Boolean isAvailable = true;
    
    @Column(name = "season_start")
    private String seasonStart; // Month when mango season starts
    
    @Column(name = "season_end")
    private String seasonEnd; // Month when mango season ends
    
    @Column(name = "ripeness_level")
    private String ripenessLevel; // Raw, Semi-ripe, Ripe, Overripe
    
    @Column(name = "shelf_life_days")
    private Integer shelfLifeDays = 7;
    
    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "image_url")
    private List<String> imageUrls = new ArrayList<>();
    
    @ElementCollection
    @CollectionTable(name = "product_tags", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();
    
    // Nutritional information
    @Column(name = "calories_per_100g")
    private Integer caloriesPer100g;
    
    @Column(name = "sugar_content")
    private String sugarContent;
    
    @Column(name = "vitamin_c")
    private String vitaminC;
    
    // Constructors
    public Product() {}
    
    public Product(String name, String variety, BigDecimal price, String unit) {
        this.name = name;
        this.variety = variety;
        this.price = price;
        this.unit = unit;
    }
    
    // Getters and Setters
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
    
    // Utility methods
    public void addImageUrl(String imageUrl) {
        this.imageUrls.add(imageUrl);
    }
    
    public void addTag(String tag) {
        this.tags.add(tag);
    }
    
    public boolean isInStock() {
        return stockQuantity != null && stockQuantity > 0;
    }
    
    public boolean isInSeason() {
        // Simple check - in real implementation, you'd check current month
        return seasonStart != null && seasonEnd != null;
    }
}