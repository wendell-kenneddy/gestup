package org.gestup.backend.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.gestup.backend.dto.ProductDTO;
import org.gestup.backend.dto.request.UpsertProductRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.Product;
import org.gestup.backend.model.User;
import org.gestup.backend.repository.ProductRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@PreAuthorize("hasAuthority('SCOPE_seller')")
public class ProductService {
    private final ProductRepository productRepository;
    private final IMapper<Product, ProductDTO> productMapper;

    public ProductService(
            ProductRepository productRepository,
            IMapper<Product, ProductDTO> productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductDTO create(UpsertProductRequest request, Authentication authentication) {
        User user = User.builder().id(authentication.getName()).build();
        Product product =  Product.builder()
                .name(request.name()).
                description(request.description()).
                price(request.price())
                .user(user)
                .build();


        return this.productMapper.entityToDTO(this.productRepository.save(product));
    }

    public ProductDTO find(String productId, Authentication authentication) throws EntityNotFoundException {
        Product product = this.productRepository.findByIdAndUserId(productId, authentication.getName())
                .orElseThrow(() -> new EntityNotFoundException("Product not found."));
        return this.productMapper.entityToDTO(product);
    }

    public List<ProductDTO> findAll(Authentication authentication) {
        List<Product> products = this.productRepository.findAllByUserId(authentication.getName());
        return products.stream().map(productMapper::entityToDTO)
                .toList();
    }

    @Transactional
    public void update(UpsertProductRequest request, String productId, Authentication authentication) {
        this.productRepository.updateProductNamePriceAndDescriptionByIdAndUserId(
                request.name(),
                request.description(),
                request.price(),
                productId,
                authentication.getName());
    }

    @Transactional
    public void delete(String productId, Authentication authentication) {
        this.productRepository.deleteByIdAndUserId(productId, authentication.getName());
    }

}
