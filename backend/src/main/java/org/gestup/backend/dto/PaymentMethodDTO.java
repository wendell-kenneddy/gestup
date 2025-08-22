package org.gestup.backend.dto;

import java.time.Instant;

public record PaymentMethodDTO(String id, String name, Instant createdAt, Instant updatedAt) {
}
