package com.aamraj.mango.config;

import com.aamraj.mango.auth.entity.Role;
import com.aamraj.mango.auth.entity.RoleName;
import com.aamraj.mango.auth.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Data initialization component to create default roles
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Override
    public void run(String... args) throws Exception {
        initializeRoles();
    }
    
    private void initializeRoles() {
        // Create default roles if they don't exist
        for (RoleName roleName : RoleName.values()) {
            if (!roleRepository.existsByRoleName(roleName)) {
                Role role = new Role(roleName, roleName.getDescription());
                roleRepository.save(role);
                System.out.println("Created role: " + roleName.name());
            }
        }
    }
}