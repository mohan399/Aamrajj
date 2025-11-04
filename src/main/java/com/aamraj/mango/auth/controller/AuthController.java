package com.aamraj.mango.auth.controller;

import com.aamraj.mango.auth.dto.JwtAuthenticationResponse;
import com.aamraj.mango.auth.dto.LoginRequest;
import com.aamraj.mango.auth.dto.SignupRequest;
import com.aamraj.mango.auth.entity.Role;
import com.aamraj.mango.auth.entity.RoleName;
import com.aamraj.mango.auth.entity.User;
import com.aamraj.mango.auth.repository.RoleRepository;
import com.aamraj.mango.auth.repository.UserRepository;
import com.aamraj.mango.auth.service.JwtTokenService;
import com.aamraj.mango.common.dto.ApiResponse;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller for login/registration
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenService jwtTokenService;
    
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmailOrPhone(),
                    loginRequest.getPassword()
                )
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            String accessToken = jwtTokenService.generateToken(authentication);
            String refreshToken = jwtTokenService.generateRefreshToken(loginRequest.getEmailOrPhone());
            
            // Get user details
            User user = userRepository.findByEmailOrPhone(loginRequest.getEmailOrPhone(), loginRequest.getEmailOrPhone())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Get primary role (assuming user has at least one role)
            String userRole = user.getRoles().iterator().next().getRoleName().name();
            
            JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                accessToken, refreshToken, userRole, user.getId(), 
                user.getEmail(), user.getFirstName(), user.getLastName()
            );
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiResponse(false, "Invalid credentials: " + e.getMessage()));
        }
    }
    
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signupRequest) {
        try {
            // Check if email already exists
            if (userRepository.existsByEmail(signupRequest.getEmail())) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Email is already taken!"));
            }
            
            // Check if phone already exists (if provided)
            if (signupRequest.getPhone() != null && userRepository.existsByPhone(signupRequest.getPhone())) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Phone number is already taken!"));
            }
            
            // Create new user
            User user = new User(
                signupRequest.getEmail(),
                signupRequest.getPhone(),
                passwordEncoder.encode(signupRequest.getPassword()),
                signupRequest.getFirstName(),
                signupRequest.getLastName()
            );
            
            // Set default role
            RoleName roleName = RoleName.valueOf(signupRequest.getRoleType());
            Role userRole = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("User Role not set."));
            
            user.addRole(userRole);
            
            User result = userRepository.save(user);
            
            return ResponseEntity.ok(new ApiResponse(true, "User registered successfully"));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error occurred during registration: " + e.getMessage()));
        }
    }
    
    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestParam String refreshToken) {
        try {
            if (jwtTokenService.validateToken(refreshToken)) {
                String username = jwtTokenService.getUsernameFromToken(refreshToken);
                String newAccessToken = jwtTokenService.generateTokenFromUsername(username);
                String newRefreshToken = jwtTokenService.generateRefreshToken(username);
                
                User user = userRepository.findByEmailOrPhone(username, username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
                
                String userRole = user.getRoles().iterator().next().getRoleName().name();
                
                JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                    newAccessToken, newRefreshToken, userRole, user.getId(), 
                    user.getEmail(), user.getFirstName(), user.getLastName()
                );
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse(false, "Invalid refresh token"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error refreshing token: " + e.getMessage()));
        }
    }
}