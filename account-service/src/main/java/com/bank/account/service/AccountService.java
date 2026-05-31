package com.bank.account.service;

import java.util.List;

import com.bank.account.dto.AccountDto;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long accountId);

    List<AccountDto> getAllAccounts();

    List<AccountDto> getAccountsByCustomerId(Long customerId);

    AccountDto updateAccount(Long accountId, AccountDto accountDto);

    void deleteAccount(Long accountId);
}