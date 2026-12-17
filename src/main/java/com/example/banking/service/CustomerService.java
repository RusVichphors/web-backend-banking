
package com.example.banking.service;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse saveCustomer(CustomerRequest request);

    List<CustomerResponse> getAll();

    CustomerResponse getCustomerById(Integer id);

    CustomerResponse updatedCustomer(Integer id, CustomerRequest request);

    void deletedCustomer(Integer id);

}
