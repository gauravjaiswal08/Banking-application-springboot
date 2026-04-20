package com.bank.service;

import com.bank.dto.DepositResponse;
import com.bank.dto.TransferRequest;
import com.bank.dto.WithdrawlResponse;
import com.bank.model.Account;

import java.util.List;

public interface BankService {
    Account createAccount(Account account);
    List<Account> getAllAccount();
    Account getByAccountNumber(String accountNumber);
    DepositResponse deposit(String accountNumber, Double amount);
    WithdrawlResponse withdraw(String accountNumber,Double amount);
    void transfer(TransferRequest request);
}
