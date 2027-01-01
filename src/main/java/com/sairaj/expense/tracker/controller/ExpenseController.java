package com.sairaj.expense.tracker.controller;

import com.sairaj.expense.tracker.dto.AuthenticatedUser;
import com.sairaj.expense.tracker.dto.ExpenseDetails;
import com.sairaj.expense.tracker.service.interfaces.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService){
        this.expenseService=expenseService;
    }

    //test api
    @GetMapping("/hello")
    public String getHello(){
        return "Hello World";
    }
    //create
    @PostMapping("/create")
    public ResponseEntity<String> createExpense(@Valid @RequestBody ExpenseDetails expenseDetails, @AuthenticationPrincipal AuthenticatedUser userDetails){
        expenseService.createExpense(expenseDetails,userDetails.getId());
        return ResponseEntity.ok("Expense Created");
    }
    //delete
    @PutMapping("/delete")
    public ResponseEntity<String> deleteExpense(@RequestParam UUID expenseId, @AuthenticationPrincipal AuthenticatedUser userDetail){
        expenseService.deleteExpense(expenseId,userDetail.getId());
        return ResponseEntity.ok("Expense Delete Successfully");
    }
    //edit
    @PatchMapping ("/edit")
    public ResponseEntity<String> editExpense(
            @RequestParam UUID expenseId,
            @RequestBody Map<String,Object> updates,
            @AuthenticationPrincipal AuthenticatedUser userDetail){
        expenseService.editExpense(expenseId,updates,userDetail.getId());
        return ResponseEntity.ok("Expense Edited");
    }
    //list
    @GetMapping("/list")
    public ResponseEntity<List<ExpenseDetails>> listExpenses(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to,
            @AuthenticationPrincipal AuthenticatedUser userDetail){
        List<ExpenseDetails> expenseDetails = expenseService.listExpenses(from,to,userDetail.getId());
        return ResponseEntity.ok(expenseDetails);
    }
}
