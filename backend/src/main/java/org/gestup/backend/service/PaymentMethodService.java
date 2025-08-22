package org.gestup.backend.service;

import jakarta.persistence.EntityNotFoundException;
import org.gestup.backend.dto.PaymentMethodDTO;
import org.gestup.backend.dto.request.UpsertPaymentMethodRequest;
import org.gestup.backend.mapper.IMapper;
import org.gestup.backend.model.PaymentMethod;
import org.gestup.backend.repository.PaymentMethodRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentMethodService {
    private final PaymentMethodRepository paymentMethodRepository;
    private final IMapper<PaymentMethod, PaymentMethodDTO> paymentMethodMapper;

    public PaymentMethodService(PaymentMethodRepository paymentMethodRepository,
            IMapper<PaymentMethod, PaymentMethodDTO> paymentMethodMapper) {
        this.paymentMethodRepository = paymentMethodRepository;
        this.paymentMethodMapper = paymentMethodMapper;
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public PaymentMethodDTO create(UpsertPaymentMethodRequest request) {
        return paymentMethodMapper.entityToDTO(
                this.paymentMethodRepository.save(PaymentMethod.builder().name(request.name()).build())
        );
    }

    @PreAuthorize("hasAuthority('SCOPE_admin') || hasAuthority('SCOPE_seller')")
    public PaymentMethodDTO find(String id) {
        return this.paymentMethodMapper.entityToDTO(this.findPaymentMethodIfExists(id));
    }

    @PreAuthorize("hasAuthority('SCOPE_admin') || hasAuthority('SCOPE_seller')")
    public List<PaymentMethodDTO> findAll() {
        return this.paymentMethodRepository.findAll().stream().map(this.paymentMethodMapper::entityToDTO).toList();
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public void update(UpsertPaymentMethodRequest request, String id) {
        this.paymentMethodRepository.updateNameById(request.name(), id);
    }

    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public void delete(String id) {
        this.paymentMethodRepository.deleteById(id);
    }

    private PaymentMethod findPaymentMethodIfExists(String id) throws EntityNotFoundException {
        return this.paymentMethodRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment Method Not Found."));
    }
}
