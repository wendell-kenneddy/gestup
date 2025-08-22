package org.gestup.backend.dto;

import java.time.Instant;

public record ProductDTO(
        String id,
        String name,
        String description,
        double price,
        Instant createdAt,
        Instant updatedAt) {
}
