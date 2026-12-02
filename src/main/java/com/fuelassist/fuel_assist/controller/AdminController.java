
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.Admin;
import com.fuelassist.fuel_assist.repository.AdminRepository;
import com.fuelassist.fuel_assist.dto.LoginRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ADMIN REGISTRATION
    @PostMapping("/register")
    public ResponseEntity<?> registerAdmin(@RequestBody Admin admin) {

        if (adminRepository.existsByEmail(admin.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Admin email already registered!"));
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        admin.setRole("ADMIN");

        Admin savedAdmin = adminRepository.save(admin);

        return ResponseEntity.ok(Map.of(
                "message", "Admin registered successfully!",
                "id", savedAdmin.getId(),
                "fullName", savedAdmin.getFullName(),
                "email", savedAdmin.getEmail()
        ));
    }

    // ADMIN LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> loginAdmin(
            @RequestBody LoginRequest request) {

        Admin admin = adminRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (admin == null ||
                !passwordEncoder.matches(
                        request.getPassword(),
                        admin.getPassword())) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "message", "Invalid admin email or password!"
                    ));
        }

        return ResponseEntity.ok(Map.of(
                "message", "Admin login successful!",
                "id", admin.getId(),
                "fullName", admin.getFullName(),
                "email", admin.getEmail(),
                "role", admin.getRole()
        ));
    }

    // CHANGE ADMIN EMAIL AND PASSWORD
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAdmin(
            @PathVariable Long id,
            @RequestBody Map<String, String> details) {

        Admin admin = adminRepository.findById(id).orElse(null);

        if (admin == null) {
            return ResponseEntity.notFound().build();
        }

        String newEmail = details.get("email");
        String newPassword = details.get("password");
        String newName = details.get("fullName");

        if (newEmail == null || newEmail.trim().isEmpty()
                || newPassword == null || newPassword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", "Email and password are required!")
            );
        }

        newEmail = newEmail.trim();

        if (adminRepository.existsByEmail(newEmail)
                && !admin.getEmail().equalsIgnoreCase(newEmail)) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", "This email is already registered!")
            );
        }

        admin.setEmail(newEmail);
        admin.setPassword(passwordEncoder.encode(newPassword));

        if (newName != null && !newName.trim().isEmpty()) {
            admin.setFullName(newName.trim());
        }

        admin.setRole("ADMIN");

        Admin updatedAdmin = adminRepository.save(admin);

        return ResponseEntity.ok(Map.of(
                "message", "Admin email and password updated successfully!",
                "id", updatedAdmin.getId(),
                "fullName", updatedAdmin.getFullName(),
                "email", updatedAdmin.getEmail()
        ));
    }
}
