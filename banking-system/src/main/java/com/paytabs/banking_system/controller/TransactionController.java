package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.TransactionRequest;
import com.paytabs.banking_system.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transaction")
    public Map<String, Object> transaction(
            @RequestBody TransactionRequest request) {

        Map<String, Object> response = new HashMap<>();

        if (request.getCard_number() == null ||
                request.getCard_number().isBlank()) {
            response.put("status", "DECLINED");
            response.put("message", "Card number is required");
            return response;
        }

        if (request.getPin() == null ||
                request.getPin().isBlank()) {
            response.put("status", "DECLINED");
            response.put("message", "PIN is required");
            return response;
        }

        if (request.getAmount() <= 0) {
            response.put("status", "DECLINED");
            response.put("message", "Amount must be positive");
            return response;
        }

        if (!"withdraw".equalsIgnoreCase(request.getType()) &&
                !"topup".equalsIgnoreCase(request.getType())) {
            response.put("status", "DECLINED");
            response.put("message", "Invalid transaction type");
            return response;
        }

        if (!request.getCard_number().startsWith("4")) {
            response.put("status", "DECLINED");
            response.put("message", "Card range not supported");
            return response;
        }

        return transactionService.processTransaction(request);
    }
}