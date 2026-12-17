
package com.example.banking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerRequest(

        @NotBlank(message = "First name is required")
        @Pattern(
                regexp = "^[a-zA-Z\\s]+$",
                message = "First name must contain letters only. No numbers or special characters allowed"
        )
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Pattern(
                regexp = "^[a-zA-Z\\s]+$",
                message = "Last name must contain letters only. No numbers or special characters allowed"
        )
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format. Example: example@gmail.com")
        String email,

        @NotBlank(message = "Phone is required")
        @Pattern(
                regexp = "^[0-9]+$",
                message = "Phone must contain numbers only"
        )
        @Size(min = 9, max = 10, message = "Phone must be 9 to 10 digits")
        String phone

) {
}
