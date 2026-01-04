package com.example.electricity_billing_system.service;

import org.springframework.stereotype.Service;

import com.example.electricity_billing_system.dto.*;
import com.example.electricity_billing_system.entity.Bill;
import com.example.electricity_billing_system.entity.Customer;
import com.example.electricity_billing_system.entity.Payment;
import com.example.electricity_billing_system.repository.BillRepository;
import com.example.electricity_billing_system.repository.CustomerRepository;
import com.example.electricity_billing_system.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.*;



@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepository billRepository;
    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;

    public List<BillResponse> getBillsForCustomer(String userId) {

        Customer customer = customerRepository.findByUserId(userId);
        if (customer == null) {
            throw new IllegalArgumentException("Invalid user");
        }

        return billRepository.findByConsumerNumber(customer.getConsumerNumber())
                .stream()
                .map(bill -> new BillResponse(
                        bill.getConsumerNumber(),
                        bill.getBillNumber(),
                        bill.getPaymentStatus(),
                        bill.getConnectionType(),
                        bill.getConnectionStatus(),
                        bill.getMobileNumber(),
                        bill.getBillPeriod(),
                        bill.getBillDate(),
                        bill.getDueDate(),
                        bill.getDisconnectionDate(),
                        bill.getDueAmount()
                ))
                .collect(Collectors.toList());
    }

    public BillCalculationResponse calculateTotal(BillCalculationRequest request) {

        double total = request.getBillNumbers()
                .stream()
                .map(billRepository::findByBillNumber)
                .filter(bill -> bill != null && bill.getPaymentStatus().equalsIgnoreCase("Unpaid"))
                .mapToDouble(Bill::getDueAmount)
                .sum();

        return new BillCalculationResponse(total);
    }

    public Map<String, Object> getBillSummary(List<String> billNumbers) {

    List<Bill> selectedBills = billNumbers.stream()
            .map(billRepository::findByBillNumber)
            .filter(bill -> bill != null && bill.getPaymentStatus().equalsIgnoreCase("Unpaid"))
            .toList();

    if (selectedBills.isEmpty()) {
        throw new IllegalArgumentException("No valid bills selected");
    }

    double totalAmount = selectedBills.stream()
            .mapToDouble(Bill::getDueAmount)
            .sum();

    List<BillResponse> billResponses = selectedBills.stream()
            .map(bill -> new BillResponse(
                    bill.getConsumerNumber(),
                    bill.getBillNumber(),
                    bill.getPaymentStatus(),
                    bill.getConnectionType(),
                    bill.getConnectionStatus(),
                    bill.getMobileNumber(),
                    bill.getBillPeriod(),
                    bill.getBillDate(),
                    bill.getDueDate(),
                    bill.getDisconnectionDate(),
                    bill.getDueAmount()
            ))
            .toList();

    return Map.of(
            "selectedBills", billResponses,
            "totalAmount", totalAmount,
            "paymentMethods", List.of("Credit Card", "Debit Card", "Net Banking")
    );
}

public Map<String, Object> payBills(
        String billNumber,
        double amount,
        String transactionType) {

    Bill bill = billRepository.findByBillNumber(billNumber);

    if (bill == null) {
        throw new IllegalArgumentException("Invalid bill number");
    }

    if (bill.getPaymentStatus().equalsIgnoreCase("Paid")) {
        throw new IllegalArgumentException("Bill already paid");
    }

    if (amount != bill.getDueAmount()) {
        throw new IllegalArgumentException("Incorrect payment amount");
    }

    // Create payment record
    Payment payment = new Payment();
    payment.setTransactionId(UUID.randomUUID().toString());
    payment.setReceiptNumber("REC-" + System.currentTimeMillis());
    payment.setTransactionDate(LocalDateTime.now());
    payment.setTransactionType(transactionType);
    payment.setTransactionStatus("Success");
    payment.setAmount(amount);
    payment.setBillNumber(billNumber);

    paymentRepository.save(payment);

    // Update bill status
    bill.setPaymentStatus("Paid");
    billRepository.save(bill);

    return Map.of(
            "paymentId", payment.getPaymentId(),
            "transactionId", payment.getTransactionId(),
            "receiptNumber", payment.getReceiptNumber(),
            "transactionDate", payment.getTransactionDate(),
            "transactionType", payment.getTransactionType(),
            "billNumber", billNumber,
            "transactionAmount", amount,
            "transactionStatus", payment.getTransactionStatus()
    );
}


public Map<String, Object> generateInvoice(String transactionId) {

    Payment payment = paymentRepository.findAll()
            .stream()
            .filter(p -> p.getTransactionId().equals(transactionId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Invalid transaction id"));

    Bill bill = billRepository.findByBillNumber(payment.getBillNumber());

    Customer customer = customerRepository
            .findByConsumerNumber(bill.getConsumerNumber());

    Map<String, Object> invoice = new HashMap<>();

    invoice.put("invoiceNumber", "INV-" + payment.getPaymentId());
    invoice.put("paymentId", payment.getPaymentId());
    invoice.put("transactionId", payment.getTransactionId());
    invoice.put("receiptNumber", payment.getReceiptNumber());

    invoice.put("consumerNumber", customer.getConsumerNumber());
    invoice.put("consumerName", customer.getFullName());
    invoice.put("consumerAddress", customer.getAddress());

    invoice.put("transactionDate", payment.getTransactionDate());
    invoice.put("transactionType", payment.getTransactionType());
    invoice.put("billNumber", payment.getBillNumber());
    invoice.put("transactionAmount", payment.getAmount());
    invoice.put("transactionStatus", payment.getTransactionStatus());

    return invoice;
}

public List<Map<String, Object>> getBillHistory(
        String userId,
        LocalDate fromDate,
        LocalDate toDate,
        String status,
        String sortBy) {

    Customer customer = customerRepository.findByUserId(userId);
    if (customer == null) {
        throw new IllegalArgumentException("Unauthorized access");
    }


    LocalDate startDate;
LocalDate endDate;

// Default: last 6 months
if (fromDate == null || toDate == null) {
    endDate = LocalDate.now();
    startDate = endDate.minusMonths(6);
} else {
    startDate = fromDate;
    endDate = toDate;
}


    List<Bill> bills = billRepository
        .findByConsumerNumber(customer.getConsumerNumber())
        .stream()
        .filter(b -> !b.getBillDate().isBefore(startDate)
                  && !b.getBillDate().isAfter(endDate))
        .toList();


    if (status != null) {
        bills = bills.stream()
                .filter(b -> b.getPaymentStatus().equalsIgnoreCase(status))
                .toList();
    }

    // Sorting
    if ("billDate".equalsIgnoreCase(sortBy)) {
        bills = bills.stream()
                .sorted(Comparator.comparing(Bill::getBillDate))
                .toList();
    } else if ("dueDate".equalsIgnoreCase(sortBy)) {
        bills = bills.stream()
                .sorted(Comparator.comparing(Bill::getDueDate))
                .toList();
    } else if ("amount".equalsIgnoreCase(sortBy)) {
        bills = bills.stream()
                .sorted(Comparator.comparing(Bill::getDueAmount))
                .toList();
    }

    if (bills.isEmpty()) {
        throw new IllegalArgumentException("No billing data found for selected period");
    }

    List<Map<String, Object>> history = new ArrayList<>();

    for (Bill bill : bills) {

        Payment payment = paymentRepository.findAll()
                .stream()
                .filter(p -> p.getBillNumber().equals(bill.getBillNumber()))
                .findFirst()
                .orElse(null);

        Map<String, Object> record = new HashMap<>();
        record.put("billDate", bill.getBillDate());
        record.put("billingPeriod", bill.getBillPeriod());
        record.put("dueDate", bill.getDueDate());
        record.put("billAmount", bill.getDueAmount());
        record.put("paymentStatus", bill.getPaymentStatus());

        record.put("paymentDate",
                payment != null ? payment.getTransactionDate() : null);
        record.put("paymentMode",
                payment != null ? payment.getTransactionType() : null);

        record.put("downloadLink",
                "/api/bills/invoice/" +
                (payment != null ? payment.getTransactionId() : ""));

        history.add(record);
    }

    return history;
}


}
