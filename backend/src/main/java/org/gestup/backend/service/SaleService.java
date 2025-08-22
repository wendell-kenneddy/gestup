package org.gestup.backend.service;

import jakarta.transaction.Transactional;
import org.gestup.backend.dto.SaleDTO;
import org.gestup.backend.dto.request.CreateSaleProductRequest;
import org.gestup.backend.dto.request.CreateSaleRequest;
import org.gestup.backend.dto.request.UpdateSaleProductRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.*;
import org.gestup.backend.repository.SaleProductRepository;
import org.gestup.backend.repository.SaleRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@PreAuthorize("hasAuthority('SCOPE_seller')")
public class SaleService {
    private final IMapper<Sale, SaleDTO> saleMapper;
    private final SaleRepository saleRepository;
    private final SaleProductRepository saleProductRepository;

    public SaleService(
            IMapper<Sale, SaleDTO> saleMapper,
            SaleRepository saleRepository,
            SaleProductRepository saleProductRepository) {
        this.saleMapper = saleMapper;
        this.saleRepository = saleRepository;
        this.saleProductRepository = saleProductRepository;
    }

    @Transactional
    public SaleDTO createSale(CreateSaleRequest request, Authentication authentication) {
        User user = User.builder().id(authentication.getName()).build();
        PaymentMethod paymentMethod = PaymentMethod.builder().id(request.paymentMethodId()).build();
        Customer customer = Customer.builder().id(request.customerId()).build();
        Sale sale = this.saleRepository.save(Sale.builder()
                .user(user)
                .customer(customer)
                .paymentMethod(paymentMethod)
                .build());
        List<SaleProduct> saleProducts = request
                .products()
                .stream()
                .map(p -> SaleProduct.builder()
                        .quantity(p.quantity())
                        .discountPercentage(p.discountPercentage())
                        .sale(sale)
                        .product(Product.builder().id(p.productId()).build())
                        .build())
                .toList();
        Sale saleWithSaleProducts = Sale.builder()
                .id(sale.getId())
                .user(sale.getUser())
                .paymentMethod(sale.getPaymentMethod())
                .customer(sale.getCustomer())
                .saleProducts(this.saleProductRepository.saveAllAndFlush(saleProducts))
                .createdAt(sale.getCreatedAt())
                .updatedAt(sale.getUpdatedAt())
                .build();
        return this.saleMapper.entityToDTO(saleWithSaleProducts);
    }

    public void addProductToSale(CreateSaleProductRequest request, String saleId) {
        Sale sale = Sale.builder().id(saleId).build();
        Product product = Product.builder().id(request.productId()).build();
        SaleProduct saleProduct = SaleProduct.builder()
                .quantity(request.quantity())
                .discountPercentage(request.discountPercentage())
                .sale(sale)
                .product(product)
                .build();
        this.saleProductRepository.save(saleProduct);
    }

    public SaleDTO find(String saleId, Authentication authentication) {
        Sale sale = this.saleRepository.findByIdAndUserId(saleId, authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Sale not found."));
        return this.saleMapper.entityToDTO(sale);
    }

    public List<SaleDTO> findAll(Authentication authentication) {
        return this.saleRepository.findAllByUserId(authentication.getName()).stream().map(this.saleMapper::entityToDTO)
                .toList();
    }

    @Transactional
    public void updateSaleProduct(UpdateSaleProductRequest request, String id, String saleId) {
        this.saleProductRepository.updateByIdAndSaleId(request.quantity(), request.discountPercentage(), id, saleId);
    }

    @Transactional
    public void delete(String saleId, Authentication authentication) {
        this.saleRepository.deleteByIdAndUserId(saleId, authentication.getName());
    }

    @Transactional
    public void removeProductFromSale(String saleId, String saleProductId) {
        this.saleProductRepository.deleteByIdAndSaleId(saleProductId, saleId);
    }

}
