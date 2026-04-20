package com.bank.repository;

import com.bank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRespository extends JpaRepository<Transaction,Long> {
    List<Transaction> findByFromAccount_AccountNumberOrToAccount_AccountNumber(
            String from, String to);
}

//Spring khud query banata hai naam se
//
//        findByFromAccount_AccountNumberOrToAccount_AccountNumber
//
//👉 Breakdown:
//
//fromAccount.accountNumber
//        OR
//toAccount.accountNumber
//
//👉 matlab:
//        👉 jis account se paisa gaya YA
//👉 jis account me paisa aaya

