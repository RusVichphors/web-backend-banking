
package com.example.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.banking.dto.AccountRequest;
import com.example.banking.dto.AccountResponse;
import com.example.banking.entity.Account;
import com.example.banking.repository.AccountRepository;
import com.example.banking.service.AccountService;

import java.util.List;

@Service
public class   AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    // Constructor
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Create Account
    @Override
    public AccountResponse saveAccount(AccountRequest request) {

        Account account = new Account();

        account.setAccountName(request.accountName());
        account.setBalance(request.balance());

        Account savedAccount = accountRepository.save(account);

        return AccountResponse.fromEntity(savedAccount);
    }

    // Get All Accounts
    @Override
    public List<AccountResponse> getAll() {

        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::fromEntity)
                .toList();
    }

    // Get Account By ID
    @Override
    public AccountResponse getAccountById(Integer id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Account not found"
                        ));

        return AccountResponse.fromEntity(account);
    }

    // Update Account
    @Override
    public AccountResponse updatedAccount(
            Integer id, AccountRequest request) {

        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Account not found"
                        ));

        existingAccount.setAccountName(request.accountName());
        existingAccount.setBalance(request.balance());

        Account updatedAccount =
                accountRepository.save(existingAccount);

        return AccountResponse.fromEntity(updatedAccount);
    }

    // Delete Account
    @Override
    public void deletedAccount(Integer id) {

        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Account not found"
                        ));

        accountRepository.delete(existingAccount);
    }
}
