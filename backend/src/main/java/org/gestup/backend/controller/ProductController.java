package org.gestup.backend.controller;

import org.gestup.backend.dto.ProductDTO;
import org.gestup.backend.dto.request.UpsertProductRequest;
import org.gestup.backend.service.ProductService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductDTO create(@RequestBody UpsertProductRequest request, Authentication authentication) {
        ProductDTO product = this.productService.create(request, authentication);
        return product;
    }

    @GetMapping
    public List<ProductDTO> findAll(Authentication authentication) {
        return this.productService.findAll(authentication);
    }

    @GetMapping("/{productId}")
    public ProductDTO find(@PathVariable String productId, Authentication authentication) {
        return this.productService.find(productId, authentication);
    }

    @PutMapping("/{productId}")
    public void update(
            @RequestBody UpsertProductRequest request,
            @PathVariable String productId,
            Authentication authentication) {
        this.productService.update(request, productId, authentication);
    }

    @DeleteMapping("/{productId}")
    public void delete(@PathVariable String productId, Authentication authentication) {
        this.productService.delete(productId, authentication);
    }

}
