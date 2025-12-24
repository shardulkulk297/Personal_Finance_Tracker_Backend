package com.app.pft.repository;

import com.app.pft.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    @Query("Select t from Transaction t WHERE t.financer.user.username = ?1")
    List<Transaction> getAllTransactions(String name);
    @Query("Select t from Transaction t WHERE t.account.id = ?1 AND t.financer.user.username = ?2")
    List<Transaction> getAccountTransactions(int accountId, String name);
    @Query("Select t from Transaction t WHERE t.transactionDate BETWEEN ?1 AND ?2 AND t.financer.user.username = ?3")
    List<Transaction> getTransactionsByDate(LocalDate startDate, LocalDate endDate, String username);
}
