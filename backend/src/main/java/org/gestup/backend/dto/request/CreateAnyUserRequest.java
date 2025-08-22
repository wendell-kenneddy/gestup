package org.gestup.backend.dto.request;


import org.gestup.backend.dto.RoleDTO;

import java.util.List;

public record CreateAnyUserRequest(String username, String email, String password, List<RoleDTO> roles) {
}
