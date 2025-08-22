package org.gestup.backend.utils;

import jakarta.persistence.EntityNotFoundException;
import org.gestup.backend.model.Role;
import org.gestup.backend.repository.RoleRepository;
import org.springframework.stereotype.Component;

@Component
public class RoleUtils {
    private final RoleRepository roleRepository;

    public RoleUtils(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role findRoleByIdIfExists(String roleId) throws EntityNotFoundException {
        return this.roleRepository.findById(roleId).orElseThrow(() -> new EntityNotFoundException("Role not found."));
    }
}
