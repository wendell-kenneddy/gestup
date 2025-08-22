package org.gestup.backend.dto.request;

public record UpsertProductRequest(String name, String description, double price) {
}
