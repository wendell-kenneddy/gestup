package org.gestup.backend.controller;

import org.gestup.backend.dto.PaymentMethodDTO;
import org.gestup.backend.dto.request.UpsertPaymentMethodRequest;
import org.gestup.backend.service.PaymentMethodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment-methods")
public class PaymentMethodController {
    private final PaymentMethodService paymentMethodService;

    public PaymentMethodController(PaymentMethodService paymentMethodService) {
        this.paymentMethodService = paymentMethodService;
    }

    @PostMapping
    public PaymentMethodDTO create(@RequestBody UpsertPaymentMethodRequest request) {
        return this.paymentMethodService.create(request);
    }

    @GetMapping("/{id}")
    public PaymentMethodDTO find(@PathVariable String id) {
        return this.paymentMethodService.find(id);
    }

    @GetMapping
    public List<PaymentMethodDTO> findAll() {
        return this.paymentMethodService.findAll();
    }

    @PutMapping("/{id}")
    public void update(@RequestBody UpsertPaymentMethodRequest request, @PathVariable String id) {
        this.paymentMethodService.update(request, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        this.paymentMethodService.delete(id);
    }
}
