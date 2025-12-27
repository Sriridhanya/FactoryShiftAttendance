package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    private final AdminUserService service;

    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<AdminUser> createAdmin(
            @RequestBody AdminUser admin) {
        return ResponseEntity.ok(service.createAdmin(admin));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminById(
            @PathVariable Long id) {

        AdminUser admin = service.getAdminById(id);
        return admin != null
                ? ResponseEntity.ok(admin)
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> updateAdmin(
            @PathVariable Long id,
            @RequestBody AdminUser admin) {

        AdminUser updated = service.updateAdmin(id, admin);
        return updated != null
                ? ResponseEntity.ok(updated)
                : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<AdminUser>> getAllAdmins() {
        return ResponseEntity.ok(service.getAllAdmins());
    }
}
