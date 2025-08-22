package org.gestup.backend.config;

import jakarta.transaction.Transactional;
import org.gestup.backend.model.Role;
import org.gestup.backend.model.User;
import org.gestup.backend.repository.RoleRepository;
import org.gestup.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Seed implements CommandLineRunner {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    @Value("${owner.username}")
    private String ownerUsername;
    @Value("${owner.email}")
    private String ownerEmail;
    @Value("${owner.password}")
    private String ownerPassword;

    public Seed(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        List<Role> roles = null;

        if (this.roleRepository.count() == 0) {
            roles = this.createRoles();
        }

        if (this.userRepository.count() == 0) {
            if (roles == null) {
                roles = this.roleRepository.findAll();
            }

            this.userRepository.save(
                    User.builder()
                            .username(this.ownerUsername)
                            .email(this.ownerEmail)
                            .password(this.passwordEncoder.encode(this.ownerPassword))
                            .roles(roles)
                    .build());
        }
    }

    private List<Role> createRoles() {
        return this.roleRepository.saveAll(List.of(
                Role.builder().name("owner").build(),
                Role.builder().name("admin").build(),
                Role.builder().name("seller").build())
        );
    }

}
