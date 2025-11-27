package com.project.employee.controller;

import com.project.employee.entity.Admin;
import com.project.employee.service.AdminService;
import com.project.employee.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AdminController {

    private final AdminService adminService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    // SIGNUP: return JWT token
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Admin admin) {
        try {
            Admin savedAdmin = adminService.signup(admin);
            return ResponseEntity.ok(Map.of("message", "Admin registered successfully: " + savedAdmin.getUsername()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }


    // SIGNIN: return JWT token
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody Admin admin){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(admin.getUsername(), admin.getPassword())
            );
            String token = jwtUtil.generateToken(admin.getUsername());
            return ResponseEntity.ok(Map.of("token", token));
        } catch (AuthenticationException e){
            return ResponseEntity.status(401).body(Map.of("message", "Invalid username or password"));
        }
    }
}
