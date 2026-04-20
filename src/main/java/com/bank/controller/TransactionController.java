package com.bank.controller;

import com.bank.dto.TransactionResponse;
import com.bank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;
    @GetMapping("/account/{accountNumber}")
    public List<TransactionResponse> getTransaction(@PathVariable String accountNumber){
        return transactionService.getTransaction(accountNumber);
    }
}
