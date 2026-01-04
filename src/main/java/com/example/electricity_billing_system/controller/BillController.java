package com.example.electricity_billing_system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electricity_billing_system.dto.*;
import com.example.electricity_billing_system.service.BillService;

import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
public class BillController {

    private final BillService billService;

    @GetMapping
    public ResponseEntity<List<BillResponse>> viewBills(
            @RequestParam String userId) {

        return ResponseEntity.ok(
                billService.getBillsForCustomer(userId)
        );
    }

    @PostMapping("/calculate")
    public ResponseEntity<BillCalculationResponse> calculateTotal(
            @RequestBody BillCalculationRequest request) {

        return ResponseEntity.ok(
                billService.calculateTotal(request)
        );
    }

    @PostMapping("/summary")
public ResponseEntity<?> viewBillSummary(
        @RequestBody List<String> billNumbers) {

    return ResponseEntity.ok(
            billService.getBillSummary(billNumbers)
    );
}


@PostMapping("/pay")
public ResponseEntity<?> payBill(
        @RequestParam String billNumber,
        @RequestParam double amount,
        @RequestParam String transactionType) {

    return ResponseEntity.ok(
            billService.payBills(billNumber, amount, transactionType)
    );
}

@GetMapping("/invoice/{transactionId}")
public ResponseEntity<?> generateInvoice(
        @PathVariable String transactionId) {

    return ResponseEntity.ok(
            billService.generateInvoice(transactionId)
    );
}


@GetMapping("/history")
public ResponseEntity<?> getBillHistory(
        @RequestParam String userId,
        @RequestParam(required = false) LocalDate fromDate,
        @RequestParam(required = false) LocalDate toDate,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String sortBy) {

    return ResponseEntity.ok(
            billService.getBillHistory(userId, fromDate, toDate, status, sortBy)
    );
}


}
