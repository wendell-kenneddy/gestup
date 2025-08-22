package org.gestup.backend.mapper;

import org.gestup.backend.dto.CustomerDTO;
import org.gestup.backend.dto.PaymentMethodDTO;
import org.gestup.backend.dto.SaleDTO;
import org.gestup.backend.dto.SaleProductDTO;
import org.gestup.backend.model.Customer;
import org.gestup.backend.model.PaymentMethod;
import org.gestup.backend.model.Sale;
import org.gestup.backend.model.SaleProduct;
import org.springframework.stereotype.Component;

@Component
public class SaleMapperImpl implements IMapper<Sale, SaleDTO> {
    private final IMapper<SaleProduct, SaleProductDTO> saleProductMapper;
    private final IMapper<Customer, CustomerDTO> customerMapper;
    private final IMapper<PaymentMethod, PaymentMethodDTO> paymentMethodMapper;

    public SaleMapperImpl(
            IMapper<SaleProduct, SaleProductDTO> saleProductMapper,
            IMapper<Customer, CustomerDTO> customerMapper,
            IMapper<PaymentMethod, PaymentMethodDTO> paymentMethodMapper) {
        this.saleProductMapper = saleProductMapper;
        this.customerMapper = customerMapper;
        this.paymentMethodMapper = paymentMethodMapper;
    }

    @Override
    public Sale DTOToEntity(SaleDTO DTO) {
        return null;
    }

    @Override
    public SaleDTO entityToDTO(Sale entity) {
        return new SaleDTO(
                entity.getId(),
                this.customerMapper.entityToDTO(entity.getCustomer()),
                this.paymentMethodMapper.entityToDTO(entity.getPaymentMethod()),
                entity.getSaleProducts().stream().map(this.saleProductMapper::entityToDTO).toList(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }
}
