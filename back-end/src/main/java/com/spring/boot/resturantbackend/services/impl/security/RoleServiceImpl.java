package com.spring.boot.resturantbackend.services.impl.security;

import com.spring.boot.resturantbackend.dto.security.RoleDto;
import com.spring.boot.resturantbackend.mappers.security.RoleMapper;
import com.spring.boot.resturantbackend.models.security.Role;
import com.spring.boot.resturantbackend.repositories.security.RoleRepo;
import com.spring.boot.resturantbackend.services.security.RoleService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final RoleMapper roleMapper;

    @Override
    public RoleDto findByRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("role.must_not_be_empty");
        }

        Role roleEntity = roleRepo.findByRole(role)
                .orElseThrow(() -> new EntityNotFoundException("error.role.not.found"));

        return roleMapper.toRoleDto(roleEntity);
    }
}
