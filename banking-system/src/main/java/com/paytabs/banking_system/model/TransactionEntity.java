package com.paytabs.banking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerUsername;

    private String maskedCardNumber;

    private String type;

    private double amount;

    private String status;

    @Column(length = 500)
    private String message;

    public TransactionEntity() {
    }

    public TransactionEntity(String customerUsername,
                             String maskedCardNumber,
                             String type,
                             double amount,
                             String status,
                             String message) {
        this.customerUsername = customerUsername;
        this.maskedCardNumber = maskedCardNumber;
        this.type = type;
        this.amount = amount;
        this.status = status;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public String getMaskedCardNumber() {
        return maskedCardNumber;
    }

    public void setMaskedCardNumber(String maskedCardNumber) {
        this.maskedCardNumber = maskedCardNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}