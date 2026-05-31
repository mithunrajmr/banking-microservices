package com.bank.transaction.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.transaction.entity.BankTransaction;

public interface TransactionRepository extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByAccountId(Long accountId);
}