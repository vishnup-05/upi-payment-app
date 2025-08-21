package com.example.upibackend.controller;

import com.example.upibackend.dto.PaymentRequest;
import com.example.upibackend.dto.PaymentResponse;
import com.example.upibackend.dto.Transaction;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.FieldError;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class PaymentController {

    private final List<Transaction> transactionHistory = Collections.synchronizedList(new ArrayList<>());
    private double balance = 10000.00; // Initial balance

    @PostMapping("/api/payments")
    public ResponseEntity<PaymentResponse> makePayment(@Valid @RequestBody PaymentRequest paymentRequest) {
        String transactionId = UUID.randomUUID().toString();
        String status;
        String message;

        if (paymentRequest.getAmount() > balance) {
            status = "FAILURE";
            message = "Insufficient balance.";
        } else if (Math.random() > 0.25) { // 75% chance of success
            status = "SUCCESS";
            message = "Payment of " + paymentRequest.getAmount() + " to " + paymentRequest.getUpiId() + " was successful.";
            balance -= paymentRequest.getAmount();
        } else {
            status = "FAILURE";
            message = "Payment of " + paymentRequest.getAmount() + " to " + paymentRequest.getUpiId() + " failed.";
        }

        Transaction transaction = new Transaction(transactionId, status, message, paymentRequest.getUpiId(), paymentRequest.getAmount(), paymentRequest.getRemarks());
        transactionHistory.add(transaction);

        return ResponseEntity.ok(new PaymentResponse(transactionId, status, message));
    }

    @GetMapping("/api/transactions")
    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    @GetMapping("/api/balance")
    public double getBalance() {
        return balance;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
}
