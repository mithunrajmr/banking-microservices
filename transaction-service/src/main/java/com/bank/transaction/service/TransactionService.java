package com.bank.transaction.service;

import java.util.List;

import com.bank.transaction.dto.TransactionDto;

public interface TransactionService {

    TransactionDto createTransaction(TransactionDto transactionDto);

    TransactionDto getTransactionById(Long transactionId);

    List<TransactionDto> getAllTransactions();

    List<TransactionDto> getTransactionsByAccountId(Long accountId);

    void deleteTransaction(Long transactionId);
}