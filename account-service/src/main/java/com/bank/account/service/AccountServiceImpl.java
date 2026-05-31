package com.bank.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bank.account.dto.AccountDto;
import com.bank.account.dto.CustomerDto;
import com.bank.account.entity.Account;
import com.bank.account.exception.ResourceNotFoundException;
import com.bank.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final RestTemplate restTemplate;

    public AccountServiceImpl(AccountRepository accountRepository, RestTemplate restTemplate) {
        this.accountRepository = accountRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        validateCustomer(accountDto.getCustomerId());

        Account account = mapToEntity(accountDto);
        Account savedAccount = accountRepository.save(account);
        return mapToDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));

        return mapToDto(account);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AccountDto> getAccountsByCustomerId(Long customerId) {
        validateCustomer(customerId);

        return accountRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto updateAccount(Long accountId, AccountDto accountDto) {
        validateCustomer(accountDto.getCustomerId());

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));

        account.setCustomerId(accountDto.getCustomerId());
        account.setAccountNumber(accountDto.getAccountNumber());
        account.setAccountType(accountDto.getAccountType());
        account.setBalance(accountDto.getBalance());
        account.setStatus(accountDto.getStatus());

        Account updatedAccount = accountRepository.save(account);
        return mapToDto(updatedAccount);
    }

    @Override
    public void deleteAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));

        accountRepository.delete(account);
    }

    private void validateCustomer(Long customerId) {
        try {
            String url = "http://localhost:8081/api/customers/" + customerId;
            restTemplate.getForObject(url, CustomerDto.class);
        } catch (Exception exception) {
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        }
    }

    private AccountDto mapToDto(Account account) {
        return new AccountDto(
                account.getAccountId(),
                account.getCustomerId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getStatus()
        );
    }

    private Account mapToEntity(AccountDto accountDto) {
        return new Account(
                accountDto.getAccountId(),
                accountDto.getCustomerId(),
                accountDto.getAccountNumber(),
                accountDto.getAccountType(),
                accountDto.getBalance(),
                accountDto.getStatus()
        );
    }
}