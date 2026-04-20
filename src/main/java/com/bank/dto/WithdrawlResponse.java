package com.bank.dto;

public class WithdrawlResponse {
    private String messege;
    private Double balance;

    public WithdrawlResponse(String messege, Double balance) {
        this.messege = messege;
        this.balance = balance;
    }

    public String getMessege() {
        return messege;
    }

    public void setMessege(String messege) {
        this.messege = messege;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
