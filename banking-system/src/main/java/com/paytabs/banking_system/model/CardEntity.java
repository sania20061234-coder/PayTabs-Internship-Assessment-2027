package com.paytabs.banking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "cards")
public class CardEntity {

    @Id
    private String cardNumber;

    @Column(nullable = false)
    private String customerUsername;

    @Column(nullable = false)
    private String pinHash;

    @Column(nullable = false)
    private double balance;

    public CardEntity() {
    }

    public CardEntity(String cardNumber, String customerUsername,
                      String pinHash, double balance) {
        this.cardNumber = cardNumber;
        this.customerUsername = customerUsername;
        this.pinHash = pinHash;
        this.balance = balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCustomerUsername() {
        return customerUsername;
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