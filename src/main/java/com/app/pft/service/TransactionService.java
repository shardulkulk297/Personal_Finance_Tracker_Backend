package com.app.pft.service;

import com.app.pft.entity.Financer;
import com.app.pft.entity.Transaction;
import com.app.pft.repository.FinancerRepository;
import com.app.pft.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private FinancerRepository financerRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    public Transaction addTransaction(Transaction transaction, String username) {
        Financer financer = financerRepository.getByUsername(username);
        transaction.setFinancer(financer);
        transaction.setTimeStamp(Instant.now());
        transaction.setTransactionDate(LocalDate.now());
        return transactionRepository.save(transaction);
    }


    public List<Transaction> getAllTransactions(String name) {

        return transactionRepository.getAllTransactions(name);
    }

    public List<Transaction> getAccountTransactions(int accountId, String name) {
        return transactionRepository.getAccountTransactions(accountId, name);
    }


    public List<Transaction> getTransactionsByDate(LocalDate startDate, LocalDate endDate, String username) {

        return transactionRepository.getTransactionsByDate(startDate, endDate, username);
    }
}
