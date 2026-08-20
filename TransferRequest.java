package com.example.banking.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public class TransferRequest {

    @JsonProperty(required = true)
    @JsonPropertyDescription("The source bank account number from which money is withdrawn")
    private String fromAccountNumber;

    @JsonProperty(required = true)
    @JsonPropertyDescription("The destination bank account number to receive the transfer amount")
    private String toAccountNumber;

    @JsonProperty(required = true)
    @JsonPropertyDescription("The total amount of money to be transferred")
    private double amount;

    @JsonPropertyDescription("An optional reason or note associated with the transaction")
    private String description;

    public TransferRequest() {}

    public TransferRequest(String fromAccountNumber, String toAccountNumber, double amount, String description) {
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.amount = amount;
        this.description = description;
    }

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    public void setFromAccountNumber(String fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

    public String getToAccountNumber() {
        return toAccountNumber;
    }

    public void setToAccountNumber(String toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}