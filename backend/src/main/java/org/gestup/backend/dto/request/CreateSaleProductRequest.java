package org.gestup.backend.dto.request;

public record CreateSaleProductRequest(String productId, int quantity, double discountPercentage) {
}
