package org.gestup.backend.service;

import org.gestup.backend.dto.RoleDTO;
import org.gestup.backend.dto.UserDTO;
import org.gestup.backend.dto.request.AddRoleToUserRequest;
import org.gestup.backend.dto.request.CreateAnyUserRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.Role;
import org.gestup.backend.model.User;
import org.gestup.backend.repository.UserRepository;
import org.gestup.backend.utils.RoleUtils;
import org.gestup.backend.utils.UserUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final IMapper<User, UserDTO> userMapper;
    private final IMapper<Role, RoleDTO> roleMapper;
    private final UserUtils userUtils;
    private final RoleUtils roleUtils;

    public UserService(
            UserRepository userRepository,
            IMapper<User, UserDTO> userMapper,
            PasswordEncoder passwordEncoder,
            IMapper<Role, RoleDTO> roleMapper,
            UserUtils userUtils,
            RoleUtils roleUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.roleMapper = roleMapper;
        this.userUtils = userUtils;
        this.roleUtils = roleUtils;
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public UserDTO createAny(CreateAnyUserRequest request) {
        List<Role> roles = request.roles().stream().map(this.roleMapper::DTOToEntity).toList();
        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password(this.passwordEncoder.encode(request.password()))
                .roles(roles)
                .build();
        return this.userMapper.entityToDTO(this.userRepository.save(user));
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public void addRoleToUser(String userId, AddRoleToUserRequest request) {
        User user = this.userUtils.findUserByIdIfExists(userId);
        Role role = this.roleUtils.findRoleByIdIfExists(request.roleId());

        if (role.getName().equals("owner"))
            throw new AccessDeniedException("");

        List<Role> userRoles = user.getRoles();

        if (userRoles.stream().anyMatch(r -> r.getId().equals(role.getId())))
            return;

        userRoles.add(role);
        this.userRepository.save(user);
    }

    @PreAuthorize("hasAuthority('SCOPE_admin') || hasAuthority('SCOPE_seller')")
    public UserDTO find(Authentication authentication) {
        User user = this.userRepository.findById(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Invalid credentials."));
        return this.userMapper.entityToDTO(user);
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public List<UserDTO> findAll() {
        return this.userRepository.findAll().stream().map(this.userMapper::entityToDTO).toList();
    }

    @PreAuthorize("hasAuthority('SCOPE_owner')")
    public void removeRoleFromUser(String userId, String roleId) {
        User user = this.userUtils.findUserByIdIfExists(userId);
        Role role = this.roleUtils.findRoleByIdIfExists(roleId);

        if (role.getName().equals("owner"))
            throw new AccessDeniedException("");

        List<Role> userRoles = user.getRoles();

        userRoles.removeIf(r -> r.getId().equals(roleId));
        this.userRepository.save(user);
    }

}
