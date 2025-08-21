package com.example.upibackend.dto;

import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private String status;
    private String message;
    private LocalDateTime timestamp;
    private String upiId;
    private Double amount;
    private String remarks;

    public Transaction(String transactionId, String status, String message, String upiId, Double amount, String remarks) {
        this.transactionId = transactionId;
        this.status = status;
        this.message = message;
        this.upiId = upiId;
        this.amount = amount;
        this.remarks = remarks;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and setters
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
