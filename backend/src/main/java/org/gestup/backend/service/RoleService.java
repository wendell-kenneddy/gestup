package org.gestup.backend.service;

import org.gestup.backend.dto.RoleDTO;
import org.gestup.backend.dto.request.CreateRoleRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.Role;
import org.gestup.backend.repository.RoleRepository;
import org.gestup.backend.utils.RoleUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@PreAuthorize("hasAuthority('SCOPE_admin')")
public class RoleService {
    private final RoleRepository roleRepository;
    private final IMapper<Role, RoleDTO> roleMapper;
    private final RoleUtils roleUtils;

    public RoleService(RoleRepository roleRepository, IMapper<Role, RoleDTO> roleMapper, RoleUtils roleUtils) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
        this.roleUtils = roleUtils;
    }

    public RoleDTO create(CreateRoleRequest request) {
        return this.roleMapper.entityToDTO(this.roleRepository.save(Role.builder().name(request.name()).build()));
    }

    public List<RoleDTO> findAll() {
        return this.roleRepository.findAll().stream().map(this.roleMapper::entityToDTO).toList();
    }

    @PreAuthorize("hasAuthority('SCOPE_owner')")
    public void delete(String roleId) throws AccessDeniedException {
        Role role = this.roleUtils.findRoleByIdIfExists(roleId);

        if (role.getName().equals("owner"))
            throw new AccessDeniedException("Cannot delete owner role.");

        this.roleRepository.deleteById(roleId);
    }
}
