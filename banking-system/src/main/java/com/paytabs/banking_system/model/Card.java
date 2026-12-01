package com.paytabs.banking_system.model;

public class Card {

    private Long id;
    private String cardNumber;
    private String pinHash;
    private double balance;

    public Card() {
    }

    public Card(Long id, String cardNumber, String pinHash, double balance) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.pinHash = pinHash;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getPinHash() {
        return pinHash;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
