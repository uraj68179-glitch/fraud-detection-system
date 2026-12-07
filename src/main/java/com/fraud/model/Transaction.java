package com.fraud.model;

public class Transaction {
    private String txnId;
    private String accountId;
    private double amount;
    private String location;
    private int riskScore;
    private String status;
    private String alertMessage;
    private String createdAt;

    public Transaction() {}

    public Transaction(String txnId, String accountId, double amount, String location) {
        this.txnId = txnId;
        this.accountId = accountId;
        this.amount = amount;
        this.location = location;
    }

    public String getTxnId() { return txnId; }
    public void setTxnId(String txnId) { this.txnId = txnId; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getRiskScore() { return riskScore; }
    public void setRiskScore(int riskScore) { this.riskScore = riskScore; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAlertMessage() { return alertMessage; }
    public void setAlertMessage(String alertMessage) { this.alertMessage = alertMessage; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}