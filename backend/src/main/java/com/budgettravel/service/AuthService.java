package com.budgettravel.service;

import com.budgettravel.dto.AuthRequest;
import com.budgettravel.dto.AuthResponse;
import com.budgettravel.entity.User;
import com.budgettravel.repository.UserRepository;
import com.budgettravel.util.CookieUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.util.Optional;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
    
    public ResponseEntity<AuthResponse> signup(AuthRequest request, HttpServletResponse response) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return ResponseEntity.badRequest().body(new AuthResponse(null, null, null, "Username already exists"));
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body(new AuthResponse(null, null, null, "Email already exists"));
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        
        userRepository.save(user);
        
        String cookie = CookieUtil.createAuthCookie(user.getId());
        response.addHeader(HttpHeaders.SET_COOKIE, cookie);
        
        return ResponseEntity.ok(new AuthResponse(user.getId(), user.getUsername(), user.getEmail(), "Signup successful"));
    }
    
    public ResponseEntity<AuthResponse> login(AuthRequest request, HttpServletResponse response) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        if (userOpt.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOpt.get().getPasswordHash())) {
            return ResponseEntity.badRequest().body(new AuthResponse(null, null, null, "Invalid credentials"));
        }
        
        User user = userOpt.get();
        String cookie = CookieUtil.createAuthCookie(user.getId());
        response.addHeader(HttpHeaders.SET_COOKIE, cookie);
        
        return ResponseEntity.ok(new AuthResponse(user.getId(), user.getUsername(), user.getEmail(), "Login successful"));
    }
    
    public ResponseEntity<Void> logout(HttpServletResponse response) {
        String cookie = CookieUtil.createLogoutCookie();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie);
        return ResponseEntity.ok().build();
    }
}