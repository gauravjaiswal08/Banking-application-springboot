package com.bank.controller;

import com.bank.dto.*;
import com.bank.model.Account;
import com.bank.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
//    @GetMapping
    @Autowired
    private BankService service;
    @PostMapping
    public Account createAccount(@RequestBody Account account){
        return service.createAccount(account);
    }
    @GetMapping
    public List<Account> getAccounts(){
        return service.getAllAccount();
    }
//    @GetMapping("/test")
//    public String test() {
//        return "Working 🔥";
//    }
     @GetMapping("/{accountNumber}")
        public Account getByAccountNumber(@PathVariable String accountNumber){
            return service.getByAccountNumber(accountNumber);
    }
    @PutMapping("/deposit")
    public DepositResponse deposit(@RequestBody DepositRequest request){
        return service.deposit(request.getAccountNumber(),request.getAmount());
    }
    @PutMapping("/withdraw")
    public WithdrawlResponse withdraw(@RequestBody WithdrawlRequest request){
        return service.withdraw(request.getAccountNumber(), request.getAmount());
    }
    @PostMapping("/transfer")
    public TransferResponse transfer(@RequestBody TransferRequest request){
        service.transfer(request);
        TransferResponse res=new TransferResponse("Transfer Successfully",request.getAmount());

        return res;
    }

}


