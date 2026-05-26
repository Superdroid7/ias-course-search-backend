package com.crusos.infrastructure.adapter.out.persistence;

import com.crusos.domain.model.Admin;
import com.crusos.domain.port.out.AdminRepositoryPort;
import com.crusos.infrastructure.adapter.out.persistence.entity.AdminEntity;
import com.crusos.infrastructure.adapter.out.persistence.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AdminPersistenceAdapter implements AdminRepositoryPort {

    private final AdminRepository adminRepository;

    @Override
    public Optional<Admin> findByEmail(String email) {
        return adminRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public Optional<Admin> findByEmailOrUsername(String email, String username) {
        return adminRepository.findByEmailOrUsername(email, username).map(this::toDomain);
    }

    @Override
    public Admin save(Admin admin) {
        AdminEntity entity = toEntity(admin);
        return toDomain(adminRepository.save(entity));
    }

    private Admin toDomain(AdminEntity entity) {
        if (entity == null) return null;
        return Admin.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .passwordHash(entity.getPasswordHash())
                .role(entity.getRole())
                .build();
    }

    private AdminEntity toEntity(Admin admin) {
        if (admin == null) return null;
        return AdminEntity.builder()
                .id(admin.getId())
                .username(admin.getUsername())
                .email(admin.getEmail())
                .passwordHash(admin.getPasswordHash())
                .role(admin.getRole())
                .build();
    }
}
