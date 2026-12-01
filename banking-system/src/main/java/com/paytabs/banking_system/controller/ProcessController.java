package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.TransactionRequest;
import com.paytabs.banking_system.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ProcessController {

    private final TransactionService transactionService;

    public ProcessController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/process")
    public Map<String, Object> process(
            @RequestBody TransactionRequest request) {

        return transactionService.processTransaction(request);
    }
}
