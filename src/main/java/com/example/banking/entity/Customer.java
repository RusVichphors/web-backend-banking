
package com.example.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "customers",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_customer_name",
                        columnNames = {"first_name", "last_name"}
                ),
                @UniqueConstraint(
                        name = "uk_customer_email",
                        columnNames = {"email"}
                ),
                @UniqueConstraint(
                        name = "uk_customer_phone",
                        columnNames = {"phone"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;
}
