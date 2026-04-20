package com.bank.dto;

public class TransferResponse {
    private String messege;
    private Double amount;

    public String getMessege() {
        return messege;
    }

    public void setMessege(String messege) {
        this.messege = messege;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public TransferResponse(String messege, Double amount) {
        this.messege = messege;
        this.amount = amount;
    }
}
