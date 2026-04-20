package com.bank.service;

import com.bank.dto.DepositResponse;
import com.bank.dto.TransferRequest;
import com.bank.dto.WithdrawlResponse;
import com.bank.enums.TransactionType;
import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRespository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BankServiceImpl implements BankService{
  @Autowired
  private AccountRepository accountRepository;
  @Autowired
  private TransactionRespository transactionRespository;
    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccount() {
        return accountRepository.findAll();
    }

    @Override
    public Account getByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber).orElseThrow(()->new RuntimeException("Account not found") );
    }

    @Override
    public DepositResponse deposit(String accountNumber, Double amount) {
        if(amount<=0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Account acc=accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account not found"));
        acc.setBalance(acc.getBalance()+amount);
         accountRepository.save(acc);
         return new DepositResponse("Deposit successfully",acc.getBalance());
    }

    @Override
    public WithdrawlResponse withdraw(String accountNumber, Double amount) {
        if(amount<=0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Account acc=accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account not found"));
        if(acc.getBalance()<amount){
            throw new InsufficientBalanceException("Insufficent balance");
        }
        acc.setBalance(acc.getBalance()-amount);
        accountRepository.save(acc);
        return new WithdrawlResponse("Withdrawal successful ",acc.getBalance());
    }

    @Override
    @Transactional
    public void transfer(TransferRequest request) {
        Account from=accountRepository.findByAccountNumber(request.getFromAccount())
                .orElseThrow(()->new RuntimeException("Sender account not found"));
        Account to=accountRepository.findByAccountNumber(request.getToAccount())
                .orElseThrow(()->new RuntimeException("Receiver account not found"));
        if(from.getBalance()<request.getAmount()){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        //Deduct
        from.setBalance(from.getBalance()- request.getAmount());

        //Add
        to.setBalance(to.getBalance()+ request.getAmount());
        accountRepository.save(from);
        accountRepository.save(to);
        Transaction t=new Transaction();
        t.setType(TransactionType.TRANSFER);
        t.setAmount(request.getAmount());
        t.setFromAccount(from);
        t.setToAccount(to);
        transactionRespository.save(t);

    }
}
