
package com.example.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.entity.Customer;
import com.example.banking.repository.CustomerRepository;
import com.example.banking.service.CustomerService;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    // Constructor
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Validate Customer ID
    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer ID must be greater than 0"
            );
        }
    }

    // Find Customer By ID
    private Customer findCustomerById(Integer id) {

        validateId(id);

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer not found with ID: " + id
                        ));
    }

    // Check Duplicate Customer Information
    private void checkDuplicateCustomer(
            CustomerRequest request, Integer id) {

        boolean duplicateName;
        boolean duplicateEmail;
        boolean duplicatePhone;

        if (id == null) {

            duplicateName =
                    customerRepository.existsByFirstNameAndLastName(
                            request.firstName(), request.lastName());

            duplicateEmail =
                    customerRepository.existsByEmail(request.email());

            duplicatePhone =
                    customerRepository.existsByPhone(request.phone());

        } else {

            duplicateName =
                    customerRepository.existsByFirstNameAndLastNameAndIdNot(
                            request.firstName(), request.lastName(), id);

            duplicateEmail =
                    customerRepository.existsByEmailAndIdNot(
                            request.email(), id);

            duplicatePhone =
                    customerRepository.existsByPhoneAndIdNot(
                            request.phone(), id);
        }

        if (duplicateName) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Customer name already exists. Please use another name."
            );
        }

        if (duplicateEmail) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists. Please use another email."
            );
        }

        if (duplicatePhone) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already exists. Please use another phone number."
            );
        }
    }

    // Create Customer
    @Override
    public CustomerResponse saveCustomer(CustomerRequest request) {

        checkDuplicateCustomer(request, null);

        Customer customer = new Customer();

        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());

        Customer savedCustomer = customerRepository.save(customer);

        return CustomerResponse.fromEntity(savedCustomer);
    }

    // Get All Customers
    @Override
    public List<CustomerResponse> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::fromEntity)
                .toList();
    }

    // Get Customer By ID
    @Override
    public CustomerResponse getCustomerById(Integer id) {

        Customer customer = findCustomerById(id);

        return CustomerResponse.fromEntity(customer);
    }

    // Update Customer
    @Override
    public CustomerResponse updatedCustomer(
            Integer id, CustomerRequest request) {

        Customer existingCustomer = findCustomerById(id);

        checkDuplicateCustomer(request, id);

        existingCustomer.setFirstName(request.firstName());
        existingCustomer.setLastName(request.lastName());
        existingCustomer.setEmail(request.email());
        existingCustomer.setPhone(request.phone());

        Customer updatedCustomer =
                customerRepository.save(existingCustomer);

        return CustomerResponse.fromEntity(updatedCustomer);
    }

    // Delete Customer
    @Override
    public void deletedCustomer(Integer id) {

        Customer existingCustomer = findCustomerById(id);

        customerRepository.delete(existingCustomer);
    }
}
