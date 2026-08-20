package com.example.banking.dto;

public class TransferResponse {
    private String status;
    private String transactionId;
    private String message;
    private double remainingBalance;

    public TransferResponse() {}

    public TransferResponse(String status, String transactionId, String message, double remainingBalance) {
        this.status = status;
        this.transactionId = transactionId;
        this.message = message;
        this.remainingBalance = remainingBalance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }
}