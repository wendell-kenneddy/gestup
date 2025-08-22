package org.gestup.backend.mapper;

import org.gestup.backend.dto.ProductDTO;
import org.gestup.backend.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapperImpl implements IMapper<Product, ProductDTO> {
    public Product DTOToEntity(ProductDTO DTO) {
        return Product.builder()
                .name(DTO.name())
                .description(DTO.description())
                .price(DTO.price())
                .build();
    }

    public ProductDTO entityToDTO(Product entity) {
        return new ProductDTO(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }
}
