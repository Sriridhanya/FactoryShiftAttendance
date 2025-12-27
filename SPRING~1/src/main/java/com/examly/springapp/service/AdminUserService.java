package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserService {

    private final AdminUserRepository repository;

    public AdminUserService(AdminUserRepository repository) {
        this.repository = repository;
    }

    public AdminUser createAdmin(AdminUser admin) {
        return repository.save(admin);
    }

    public AdminUser getAdminById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public AdminUser updateAdmin(Long id, AdminUser admin) {
        return repository.findById(id).map(existing -> {
            existing.setUsername(admin.getUsername());
            existing.setPassword(admin.getPassword());
            return repository.save(existing);
        }).orElse(null);
    }

    public List<AdminUser> getAllAdmins() {
        return repository.findAll();
    }
}
