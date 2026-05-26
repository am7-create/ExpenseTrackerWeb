package com.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseRepository repo;

    @GetMapping("/")
    public String index(Model model) {
        List<Expense> expenses = repo.findAll();
        double total = expenses.stream()
                               .mapToDouble(Expense::getAmount)
                               .sum();
        model.addAttribute("expenses", expenses);
        model.addAttribute("total", total);
        model.addAttribute("newExpense", new Expense());
        return "index";
    }

    @PostMapping("/add")
    public String addExpense(@ModelAttribute Expense expense) {
        repo.save(expense);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/filter")
    public String filterByCategory(@RequestParam String category,
                                   Model model) {
        List<Expense> expenses = repo.findByCategory(category);
        double total = expenses.stream()
                               .mapToDouble(Expense::getAmount)
                               .sum();
        model.addAttribute("expenses", expenses);
        model.addAttribute("total", total);
        model.addAttribute("newExpense", new Expense());
        return "index";
    }
}