package com.example.electricity_billing_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electricity_billing_system.dto.ComplaintRequest;
import com.example.electricity_billing_system.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping("/register")
public ResponseEntity<?> registerComplaint(
        @RequestBody ComplaintRequest request) {

    return ResponseEntity.ok(
            complaintService.registerComplaint(
                    request.getComplaintType(),
                    request.getCategory(),
                    request.getDescription(),
                    request.getPreferredContactMethod(),
                    request.getContactDetails()
            )
    );
}

@GetMapping("/status")
public ResponseEntity<?> checkComplaintStatus(
        @RequestParam(required = false) Long complaintId,
        @RequestParam(required = false) String status) {

    return ResponseEntity.ok(
            complaintService.getComplaintStatus(complaintId, status)
    );
}


@GetMapping("/history")
public ResponseEntity<?> viewComplaintHistory() {

    return ResponseEntity.ok(
            complaintService.getComplaintHistory()
    );
}


}
