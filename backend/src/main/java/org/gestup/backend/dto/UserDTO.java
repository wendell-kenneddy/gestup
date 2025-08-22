package org.gestup.backend.dto;

import java.time.Instant;
import java.util.List;

public record UserDTO(String username, String email, List<RoleDTO> roles, Instant createdAt, Instant updatedAt) {
}
