package org.gestup.backend.mapper;

import org.gestup.backend.dto.PaymentMethodDTO;
import org.gestup.backend.model.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class PaymentMethodMapperImpl implements IMapper<PaymentMethod, PaymentMethodDTO> {
    public PaymentMethod DTOToEntity(PaymentMethodDTO DTO) {
        return PaymentMethod.builder().name(DTO.name()).build();
    }

    public PaymentMethodDTO entityToDTO(PaymentMethod entity) {
        return new PaymentMethodDTO(entity.getId(), entity.getName(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
