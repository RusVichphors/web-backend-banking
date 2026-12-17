
package com.example.banking.controller;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponse createCustomer(
            @Valid @RequestBody CustomerRequest customerRequest) {
        return customerService.saveCustomer(customerRequest);
    }

    @GetMapping
    public List<CustomerResponse> getAll() {
        return customerService.getAll();
    }

    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public CustomerResponse updatedCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerRequest customer) {
        return customerService.updatedCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deletedCustomer(@PathVariable Integer id) {
        customerService.deletedCustomer(id);
        return "Deleted success";
    }
}
