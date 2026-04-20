package com.bank.service;

import com.bank.dto.TransactionResponse;
import com.bank.model.Transaction;
import com.bank.repository.TransactionRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TransactionServiceImpl implements TransactionService {
    @Autowired
    private TransactionRespository transactionRespository;
    @Override
    public List<TransactionResponse> getTransaction(String accountNumber) {
        //Step 1-Db se data fetch
        List<Transaction> transactions =
                transactionRespository
                        .findByFromAccount_AccountNumberOrToAccount_AccountNumber(
                                accountNumber, accountNumber);

        // Step 2:Entity->DTO conversion
     return transactions.stream().map(t->{
         TransactionResponse res=new TransactionResponse();
         res.setType(t.getType().name());
         // amount
         res.setAmount(t.getAmount());
         if(t.getFromAccount()!=null){
             res.setFromAccount(t.getFromAccount().getAccountNumber());
         }
         if(t.getToAccount()!=null){
             res.setToAccount(t.getToAccount().getAccountNumber());
         }
         res.setTimestamp(t.getTimestamp());
         return res;
     }).toList();
    }
}
