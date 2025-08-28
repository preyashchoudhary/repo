package com.example.finance.controller;

import com.example.finance.model.Transaction;
import com.example.finance.service.TransactionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public String listTransactions(Model model) {
        model.addAttribute("transactions", service.getAll());
        return "transactions";
    }

    @GetMapping("/add")
    public String addTransactionForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        return "add-transaction";
    }

    @PostMapping("/add")
    public String saveTransaction(@ModelAttribute Transaction transaction) {
        service.save(transaction);
        return "redirect:/transactions";
    }

    @GetMapping("/edit/{id}")
    public String editTransactionForm(@PathVariable Long id, Model model) {
        model.addAttribute("transaction", service.getById(id));
        return "edit-transaction";
    }

    @PostMapping("/edit/{id}")
    public String updateTransaction(@PathVariable Long id, @ModelAttribute Transaction transaction) {
        transaction.setId(id);
        service.save(transaction);
        return "redirect:/transactions";
    }

    @GetMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/transactions";
    }
}
