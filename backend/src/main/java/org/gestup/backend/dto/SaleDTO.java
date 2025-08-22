package org.gestup.backend.dto;

import java.time.Instant;
import java.util.List;

public record SaleDTO(
        String id,
        CustomerDTO customer,
        PaymentMethodDTO paymentMethod,
        List<SaleProductDTO> saleProducts,
        Instant createdAt,
        Instant updatedAt) {
}
