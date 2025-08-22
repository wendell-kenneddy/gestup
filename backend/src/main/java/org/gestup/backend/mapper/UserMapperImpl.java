package org.gestup.backend.mapper;

import org.gestup.backend.dto.RoleDTO;
import org.gestup.backend.dto.UserDTO;
import org.gestup.backend.model.Role;
import org.gestup.backend.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements IMapper<User, UserDTO> {
    private final IMapper<Role, RoleDTO> roleMapper;

    public UserMapperImpl(IMapper<Role, RoleDTO> roleMapper) {
        this.roleMapper = roleMapper;
    }

    public UserDTO entityToDTO(User entity) {
        return new UserDTO(
                entity.getUsername(),
                entity.getEmail(),
                entity.getRoles().stream().map(this.roleMapper::entityToDTO).toList(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }

    @Override
    public User DTOToEntity(UserDTO DTO) {
        return User.builder()
                .username(DTO.username())
                .email(DTO.email())
                .build();
    }
}
