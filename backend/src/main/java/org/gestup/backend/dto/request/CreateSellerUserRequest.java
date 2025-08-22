package org.gestup.backend.dto.request;

public record CreateSellerUserRequest(String username, String email, String password) {
}
