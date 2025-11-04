package com.aamraj.mango.auth.repository;

import com.aamraj.mango.auth.entity.Role;
import com.aamraj.mango.auth.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Role entity
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    Optional<Role> findByRoleName(RoleName roleName);
    
    boolean existsByRoleName(RoleName roleName);
}