package org.gestup.backend.controller;

import org.gestup.backend.dto.CustomerDTO;
import org.gestup.backend.dto.request.UpsertCustomerRequest;
import org.gestup.backend.service.CustomerService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerDTO create(@RequestBody UpsertCustomerRequest request, Authentication authentication) {
        return this.customerService.create(request, authentication);
    }

    @GetMapping("/{customerId}")
    public CustomerDTO find(@PathVariable String customerId, Authentication authentication) {
        return this.customerService.find(customerId, authentication);
    }

    @GetMapping
    public List<CustomerDTO> findAll(Authentication authentication) {
        return this.customerService.findAll(authentication);
    }

    @PutMapping("/{customerId}")
    public void update(
            @RequestBody UpsertCustomerRequest request,
            @PathVariable String customerId,
            Authentication authentication) {
        this.customerService.update(request, customerId, authentication);
    }

    @DeleteMapping("/{customerId}")
    public void delete(@PathVariable String customerId, Authentication authentication) {
        this.customerService.delete(customerId, authentication);
    }
}
