package com.paytabs.banking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "cards")
public class CardEntity {

    @Id
    @Column(name = "card_number_hash", nullable = false, length = 64)
    private String cardNumberHash;

    @Column(name = "encrypted_card_number", nullable = false, length = 512)
    private String encryptedCardNumber;

    @Column(nullable = false)
    private String customerUsername;

    @Column(nullable = false)
    private String pinHash;

    @Column(nullable = false)
    private double balance;

    public CardEntity() {
    }

    public CardEntity(String cardNumberHash, String encryptedCardNumber,
                      String customerUsername, String pinHash, double balance) {
        this.cardNumberHash = cardNumberHash;
        this.encryptedCardNumber = encryptedCardNumber;
        this.customerUsername = customerUsername;
        this.pinHash = pinHash;
        this.balance = balance;
    }

    public String getCardNumberHash() {
        return cardNumberHash;
    }

    public String getEncryptedCardNumber() {
        return encryptedCardNumber;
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
