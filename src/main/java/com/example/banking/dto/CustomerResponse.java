
package com.example.banking.dto;

import com.example.banking.entity.Customer;

public record CustomerResponse(
        Integer id,
        String firstName,
        String lastName,
        String email,
        String phone
) {

    public static CustomerResponse fromEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}
