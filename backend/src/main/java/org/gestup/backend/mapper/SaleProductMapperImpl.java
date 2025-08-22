package org.gestup.backend.mapper;

import org.gestup.backend.dto.ProductDTO;
import org.gestup.backend.dto.SaleProductDTO;
import org.gestup.backend.model.Product;
import org.gestup.backend.model.SaleProduct;
import org.springframework.stereotype.Component;

@Component
public class SaleProductMapperImpl implements IMapper<SaleProduct, SaleProductDTO> {
    private final IMapper<Product, ProductDTO> productMapper;

    public SaleProductMapperImpl(IMapper<Product, ProductDTO> productMapper) {
        this.productMapper = productMapper;
    }

    public SaleProductDTO entityToDTO(SaleProduct entity) {
        return new SaleProductDTO(
                entity.getId(),
                this.productMapper.entityToDTO(entity.getProduct()),
                entity.getQuantity(),
                entity.getDiscountPercentage(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }

    public SaleProduct DTOToEntity(SaleProductDTO DTO) {
        return SaleProduct.builder()
                .quantity(DTO.quantity())
                .discountPercentage(DTO.discountPercentage())
                .product(this.productMapper.DTOToEntity(DTO.product()))
                .build();
    }
}
