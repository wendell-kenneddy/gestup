package org.gestup.backend.mapper;

import org.gestup.backend.dto.CustomerDTO;
import org.gestup.backend.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapperImpl implements IMapper<Customer, CustomerDTO> {
    @Override
    public Customer DTOToEntity(CustomerDTO DTO) {
        return Customer.builder().name(DTO.name()).build();
    }

    public CustomerDTO entityToDTO(Customer entity) {
        return new CustomerDTO(entity.getId(), entity.getName(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
