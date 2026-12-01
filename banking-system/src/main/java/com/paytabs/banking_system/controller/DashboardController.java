package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.TransactionRequest;
import com.paytabs.banking_system.service.TransactionService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DashboardController {

    private final TransactionService transactionService;

    public DashboardController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/dashboard";
        }
        return "redirect:/customer/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("transactions",
                transactionService.getTransactions());
        return "admin-dashboard";
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard(Authentication authentication,
                                    Model model) {
        String username = authentication.getName();

        model.addAttribute("transactions",
                transactionService.getCustomerTransactions(username));
        model.addAttribute("balance",
                transactionService.getCustomerBalance(username));

        return "customer-dashboard";
    }

    @PostMapping("/customer/topup")
    public String topup(@ModelAttribute TransactionRequest request,
                        RedirectAttributes redirectAttributes) {

        request.setType("topup");

        var result = transactionService.processTransaction(request);

        redirectAttributes.addFlashAttribute(
                "message", result.get("message"));
        redirectAttributes.addFlashAttribute(
                "status", result.get("status"));

        return "redirect:/customer/dashboard";
    }

    @PostMapping("/customer/withdraw")
    public String withdraw(@ModelAttribute TransactionRequest request,
                           RedirectAttributes redirectAttributes) {

        request.setType("withdraw");

        var result = transactionService.processTransaction(request);

        redirectAttributes.addFlashAttribute(
                "message", result.get("message"));
        redirectAttributes.addFlashAttribute(
                "status", result.get("status"));

        return "redirect:/customer/dashboard";
    }
}