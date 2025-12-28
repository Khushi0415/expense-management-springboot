package com.example.expenseapp.service;

import com.example.expenseapp.entity.Expense;
import com.example.expenseapp.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repository;

    // POST
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // GET
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // PUT
    public Expense updateExpense(Long id, Expense newExpense) {
        Expense oldExpense = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        oldExpense.setAmount(newExpense.getAmount());
        oldExpense.setDescription(newExpense.getDescription());

        return repository.save(oldExpense);
    }

    // DELETE
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}
