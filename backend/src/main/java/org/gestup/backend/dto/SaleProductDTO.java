package org.gestup.backend.dto;

import java.time.Instant;

public record SaleProductDTO(
                String id,
                ProductDTO product,
                int quantity,
                double discountPercentage,
                Instant createdAt,
                Instant updatedAt) {
}
