package org.gestup.backend.controller;

import org.gestup.backend.dto.SaleDTO;
import org.gestup.backend.dto.request.CreateSaleProductRequest;
import org.gestup.backend.dto.request.CreateSaleRequest;
import org.gestup.backend.dto.request.UpdateSaleProductRequest;
import org.gestup.backend.service.SaleService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sales")
public class SaleController {
    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public SaleDTO create(@RequestBody CreateSaleRequest request, Authentication authentication) {
        return this.saleService.createSale(request, authentication);
    }

    @PostMapping("/{saleId}/products")
    public void addProductToSale(@RequestBody CreateSaleProductRequest request, @PathVariable String saleId) {
        this.saleService.addProductToSale(request, saleId);
    }

    @GetMapping("/{saleId}")
    public SaleDTO find(@PathVariable String saleId, Authentication authentication) {
        return this.saleService.find(saleId, authentication);
    }

    @GetMapping
    public List<SaleDTO> findAll(Authentication authentication) {
        return this.saleService.findAll(authentication);
    }

    @PutMapping("/{saleId}/products/{saleProductId}")
    public void update(
            @RequestBody UpdateSaleProductRequest request,
            @PathVariable String saleId,
            @PathVariable String saleProductId) {
        this.saleService.updateSaleProduct(request, saleProductId, saleId);
    }

    @DeleteMapping("/{saleId}")
    public void delete(@PathVariable String saleId, Authentication authentication) {
        this.saleService.delete(saleId, authentication);
    }

    @DeleteMapping("/{saleId}/products/{saleProductId}")
    public void removeProductFromSale(@PathVariable String saleId, @PathVariable String saleProductId) {
        this.saleService.removeProductFromSale(saleId, saleProductId);
    }
}
