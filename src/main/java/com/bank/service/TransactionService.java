package com.bank.service;

import com.bank.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {
    List<TransactionResponse> getTransaction(String accountNumber);
}
