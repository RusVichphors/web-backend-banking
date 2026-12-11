
package com.example.banking.dto;
import lombok.Builder;
import com.example.banking.entity.Account;

import java.math.BigDecimal;
@Builder
// Data the API sends back to the client
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {

    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
