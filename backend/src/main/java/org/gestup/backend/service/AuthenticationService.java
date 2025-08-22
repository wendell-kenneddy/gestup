package org.gestup.backend.service;

import jakarta.persistence.EntityNotFoundException;
import org.gestup.backend.dto.UserDTO;
import org.gestup.backend.dto.request.CreateSellerUserRequest;
import org.gestup.backend.dto.request.LoginRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.Role;
import org.gestup.backend.model.User;
import org.gestup.backend.repository.RoleRepository;
import org.gestup.backend.repository.UserRepository;
import org.gestup.backend.security.UserDetailsImpl;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final DaoAuthenticationProvider daoAuthenticationProvider;

    public AuthenticationService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            JwtService jwtService,
            PasswordEncoder passwordEncoder,
            DaoAuthenticationProvider daoAuthenticationProvider,
            IMapper<User, UserDTO> userMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.daoAuthenticationProvider = daoAuthenticationProvider;
    }

    public String register(CreateSellerUserRequest request) {
        User user = this.createNewSellerUser(request);
        UserDetails userDetails = new UserDetailsImpl(this.userRepository.save(user));
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities());
        return jwtService.generateToken(authentication, user.getId());
    }

    public String login(LoginRequest request) {
        User user = User.builder().email(request.email()).password(request.password()).build();
        UsernamePasswordAuthenticationToken token = UsernamePasswordAuthenticationToken.unauthenticated(
                user.getEmail(),
                user.getPassword());
        Authentication authentication = daoAuthenticationProvider.authenticate(token);
        return jwtService.generateToken(authentication, ((UserDetailsImpl) authentication.getPrincipal()).getId());
    }

    private User createNewSellerUser(CreateSellerUserRequest request) throws EntityNotFoundException {
        Role sellerRole = this.roleRepository.findByName("seller")
                .orElseThrow(() -> new EntityNotFoundException("Role not found."));
        List<Role> roles = List.of(sellerRole);
        return User.builder()
                .username(request.username())
                .email(request.email())
                .password(this.passwordEncoder.encode(request.password()))
                .roles(roles)
                .build();
    }
}