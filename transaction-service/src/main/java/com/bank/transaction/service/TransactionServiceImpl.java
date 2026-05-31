package com.bank.transaction.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bank.transaction.dto.AccountDto;
import com.bank.transaction.dto.TransactionDto;
import com.bank.transaction.entity.BankTransaction;
import com.bank.transaction.exception.ResourceNotFoundException;
import com.bank.transaction.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final RestTemplate restTemplate;

    public TransactionServiceImpl(TransactionRepository transactionRepository, RestTemplate restTemplate) {
        this.transactionRepository = transactionRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public TransactionDto createTransaction(TransactionDto transactionDto) {
        validateAccount(transactionDto.getAccountId());

        BankTransaction transaction = mapToEntity(transactionDto);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setStatus("SUCCESS");

        BankTransaction savedTransaction = transactionRepository.save(transaction);
        return mapToDto(savedTransaction);
    }

    @Override
    public TransactionDto getTransactionById(Long transactionId) {
        BankTransaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + transactionId));

        return mapToDto(transaction);
    }

    @Override
    public List<TransactionDto> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionDto> getTransactionsByAccountId(Long accountId) {
        validateAccount(accountId);

        return transactionRepository.findByAccountId(accountId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTransaction(Long transactionId) {
        BankTransaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + transactionId));

        transactionRepository.delete(transaction);
    }

    private void validateAccount(Long accountId) {
        try {
            String url = "http://localhost:8082/api/accounts/" + accountId;
            restTemplate.getForObject(url, AccountDto.class);
        } catch (Exception exception) {
            throw new ResourceNotFoundException("Account not found with id: " + accountId);
        }
    }

    private TransactionDto mapToDto(BankTransaction transaction) {
        return new TransactionDto(
                transaction.getTransactionId(),
                transaction.getAccountId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getTransactionDate(),
                transaction.getStatus()
        );
    }

    private BankTransaction mapToEntity(TransactionDto transactionDto) {
        return new BankTransaction(
                transactionDto.getTransactionId(),
                transactionDto.getAccountId(),
                transactionDto.getTransactionType(),
                transactionDto.getAmount(),
                transactionDto.getTransactionDate(),
                transactionDto.getStatus()
        );
    }
}