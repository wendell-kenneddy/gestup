package org.gestup.backend.mapper;

import org.gestup.backend.dto.RoleDTO;
import org.gestup.backend.model.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapperImpl implements IMapper<Role, RoleDTO> {
    @Override
    public Role DTOToEntity(RoleDTO DTO) {
        return Role.builder().name(DTO.name()).build();
    }

    @Override
    public RoleDTO entityToDTO(Role entity) {
        return new RoleDTO(entity.getId(), entity.getName());
    }
}
