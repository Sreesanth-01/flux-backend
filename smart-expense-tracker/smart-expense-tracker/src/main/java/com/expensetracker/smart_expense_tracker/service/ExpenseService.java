package com.expensetracker.smart_expense_tracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.expensetracker.smart_expense_tracker.dto.request.ExpenseRequest;
import com.expensetracker.smart_expense_tracker.dto.request.UpdateExpenseRequest;
import com.expensetracker.smart_expense_tracker.dto.response.CategorySummaryResponse;
import com.expensetracker.smart_expense_tracker.dto.response.DailySummaryResponse;
import com.expensetracker.smart_expense_tracker.dto.response.MonthlySummaryResponse;
import com.expensetracker.smart_expense_tracker.dto.response.YearlySummaryResponse;
import com.expensetracker.smart_expense_tracker.model.Expense;

public interface ExpenseService {
    void addExpense(ExpenseRequest request,String email);

    Page<Expense> getExpenses(String email,Pageable pageable);
    
    Expense updateExpense(long id,String email,UpdateExpenseRequest request);

    void deleteExpense(long id,String email);

    Page<Expense> getExpensesByDateRange(String email,LocalDate startDate,LocalDate endDate,Pageable pageable);

    Page<Expense> getExpensesByCategory(String email,String category,Pageable pageable);

    MonthlySummaryResponse getMonthlySummary(String email, int year, int month);

    YearlySummaryResponse getYearlySummary(String email, int year);

    List<CategorySummaryResponse> getCategorySummary(String email);

    List<DailySummaryResponse> getDailySummary(String email);


}
