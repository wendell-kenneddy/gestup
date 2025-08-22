package org.gestup.backend.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.gestup.backend.dto.CustomerDTO;
import org.gestup.backend.dto.request.UpsertCustomerRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.Customer;
import org.gestup.backend.model.User;
import org.gestup.backend.repository.CustomerRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@PreAuthorize("hasAuthority('SCOPE_seller')")
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final IMapper<Customer, CustomerDTO> customerMapper;

    public CustomerService(
            CustomerRepository customerRepository,
            IMapper<Customer, CustomerDTO> customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    public CustomerDTO create(UpsertCustomerRequest request, Authentication authentication) {
        User user = User.builder().id(authentication.getName()).build();
        Customer customer = Customer.builder()
                .name(request.name())
                .user(user)
                .build();
        return this.customerMapper.entityToDTO(this.customerRepository.save(customer));
    }

    public CustomerDTO find(String customerId, Authentication authentication) throws EntityNotFoundException {
        Customer customer = this.customerRepository
                .findByIdAndUserId(customerId, authentication.getName())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found."));
        return this.customerMapper.entityToDTO(customer);
    }

    public List<CustomerDTO> findAll(Authentication authentication) {
        return this.customerRepository
                .findAllByUserId(authentication.getName())
                .stream()
                .map(this.customerMapper::entityToDTO)
                .toList();
    }

    @Transactional
    public void update(UpsertCustomerRequest request, String customerId, Authentication authentication) {
        this.customerRepository.updateCustomerNameByIdAndUserId(request.name(), customerId, authentication.getName());
    }

    @Transactional
    public void delete(String customerId, Authentication authentication) {
        this.customerRepository.deleteByIdAndUserId(customerId, authentication.getName());
    }

}
