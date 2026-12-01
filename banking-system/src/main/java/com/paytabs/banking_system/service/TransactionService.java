package com.paytabs.banking_system.service;

import com.paytabs.banking_system.model.CardEntity;
import com.paytabs.banking_system.model.TransactionEntity;
import com.paytabs.banking_system.model.TransactionRequest;
import com.paytabs.banking_system.repository.CardRepository;
import com.paytabs.banking_system.repository.TransactionRepository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;
    private final CardEncryptionService cardEncryptionService;

    public TransactionService(
            CardRepository cardRepository,
            TransactionRepository transactionRepository,
            CardEncryptionService cardEncryptionService) {

        this.cardRepository = cardRepository;
        this.transactionRepository = transactionRepository;
        this.cardEncryptionService = cardEncryptionService;
    }

    @PostConstruct
    public void initialize() {
        String cardNumber = "4111111111111111";
        String cardHash = cardEncryptionService.hashCardNumber(cardNumber);

        if (!cardRepository.existsById(cardHash)) {
            CardEntity card = new CardEntity(
                    cardHash,
                    cardEncryptionService.encryptCardNumber(cardNumber),
                    "customer",
                    hashPin("1234"),
                    10000.0
            );

            cardRepository.save(card);
        }
    }

    public String hashPin(String pin) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(
                    pin.getBytes(StandardCharsets.UTF_8)
            );
            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new RuntimeException("PIN hashing failed", e);
        }
    }

    @Transactional
    public synchronized Map<String, Object> processTransaction(
            TransactionRequest request) {

        Map<String, Object> response = new HashMap<>();

        if (request.getCard_number() == null ||
                request.getCard_number().isBlank() ||
                request.getPin() == null ||
                request.getPin().isBlank() ||
                request.getType() == null ||
                request.getType().isBlank()) {

            return decline(response, "Missing required fields");
        }

        String cardNumber = request.getCard_number();
        String pin = request.getPin();
        String type = request.getType().toLowerCase();
        double amount = request.getAmount();

        if (!Double.isFinite(amount) || amount <= 0) {
            return decline(response, "Amount must be greater than zero");
        }

        if (!type.equals("withdraw") && !type.equals("topup")) {
            return decline(response, "Invalid transaction type");
        }

        if (!cardNumber.startsWith("4")) {
            return decline(response, "Card range not supported");
        }

        String cardHash = cardEncryptionService.hashCardNumber(cardNumber);

        CardEntity card = cardRepository.findById(cardHash).orElse(null);

        if (card == null) {
            return decline(response, "Invalid card");
        }

        if (!hashPin(pin).equals(card.getPinHash())) {
            return decline(response, "Invalid PIN");
        }

        if (type.equals("withdraw")) {
            if (card.getBalance() < amount) {
                return decline(response, "Insufficient balance");
            }

            card.setBalance(card.getBalance() - amount);

        } else {
            card.setBalance(card.getBalance() + amount);
        }

        cardRepository.save(card);

        TransactionEntity transaction = new TransactionEntity(
                card.getCustomerUsername(),
                maskCard(cardNumber),
                type,
                amount,
                "SUCCESS",
                "Transaction completed successfully"
        );

        transactionRepository.save(transaction);

        response.put("status", "SUCCESS");
        response.put("message", "Transaction completed successfully");
        response.put("balance", card.getBalance());
        response.put("transactionId", transaction.getId());

        return response;
    }

    private Map<String, Object> decline(
            Map<String, Object> response, String message) {

        response.put("status", "DECLINED");
        response.put("message", message);

        return response;
    }

    private String maskCard(String cardNumber) {
        return "************" +
                cardNumber.substring(cardNumber.length() - 4);
    }

    public List<TransactionEntity> getTransactions() {
        return transactionRepository.findAll();
    }

    public List<TransactionEntity> getCustomerTransactions(String username) {
        return transactionRepository.findByCustomerUsername(username);
    }

    public double getCustomerBalance(String username) {
        return cardRepository.findAll().stream()
                .filter(card -> card.getCustomerUsername().equals(username))
                .mapToDouble(Card -> Card.getBalance())
                .sum();
    }
}
