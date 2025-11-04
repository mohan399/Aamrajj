package com.aamraj.mango.auth.entity;

import com.aamraj.mango.common.entity.BaseEntity;
import jakarta.persistence.*;

/**
 * Permission Entity for fine-grained access control
 */
@Entity
@Table(name = "permissions")
public class Permission extends BaseEntity {
    
    @Column(name = "permission_name", nullable = false, unique = true)
    private String permissionName;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "resource")
    private String resource;
    
    @Column(name = "action")
    private String action;
    
    // Constructors
    public Permission() {}
    
    public Permission(String permissionName, String description, String resource, String action) {
        this.permissionName = permissionName;
        this.description = description;
        this.resource = resource;
        this.action = action;
    }
    
    // Getters and Setters
    public String getPermissionName() {
        return permissionName;
    }
    
    public void setPermissionName(String permissionName) {
        this.permissionName = permissionName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getResource() {
        return resource;
    }
    
    public void setResource(String resource) {
        this.resource = resource;
    }
    
    public String getAction() {
        return action;
    }
    
    public void setAction(String action) {
        this.action = action;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Permission permission = (Permission) obj;
        return permissionName != null ? permissionName.equals(permission.permissionName) : permission.permissionName == null;
    }
    
    @Override
    public int hashCode() {
        return permissionName != null ? permissionName.hashCode() : 0;
    }
}