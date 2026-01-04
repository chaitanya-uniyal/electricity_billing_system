package com.example.electricity_billing_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.electricity_billing_system.entity.Complaint;
import com.example.electricity_billing_system.repository.ComplaintRepository;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public Map<String, Object> registerComplaint(
            String complaintType,
            String category,
            String description,
            String preferredContactMethod,
            String contactDetails) {

        if (complaintType == null || category == null || description == null) {
            throw new IllegalArgumentException("All fields are required");
        }

        Complaint complaint = new Complaint();
        complaint.setComplaintType(complaintType);
        complaint.setCategory(category);
        complaint.setDescription(description);
        complaint.setPreferredContactMethod(preferredContactMethod);
        complaint.setContactDetails(contactDetails);
        complaint.setStatus("Registered");
        complaint.setCreatedAt(LocalDateTime.now());

        complaintRepository.save(complaint);

        // Simple estimated resolution time logic
        String resolutionTime =
                complaintType.equalsIgnoreCase("Power Outage")
                        ? "24 Hours"
                        : "48 Hours";

        Map<String, Object> response = new HashMap<>();
        response.put("complaintId", complaint.getComplaintId());
        response.put("status", complaint.getStatus());
        response.put("estimatedResolutionTime", resolutionTime);
        response.put("complaintSummary", description);

        return response;
    }


    public List<Map<String, Object>> getComplaintStatus(
        Long complaintId,
        String status) {

    List<Complaint> complaints;

    if (complaintId != null) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid complaint id"));
        complaints = List.of(complaint);

    } else if (status != null) {
        complaints = complaintRepository.findByStatus(status);

        if (complaints.isEmpty()) {
            throw new IllegalArgumentException(
                    "No complaints found with given status");
        }

    } else {
        throw new IllegalArgumentException(
                "Either complaintId or status must be provided");
    }

    List<Map<String, Object>> response = new ArrayList<>();

    for (Complaint c : complaints) {
        Map<String, Object> record = new HashMap<>();
        record.put("complaintId", c.getComplaintId());
        record.put("submissionDate", c.getCreatedAt());
        record.put("complaintType", c.getComplaintType());
        record.put("status", c.getStatus());
        response.add(record);
    }

    return response;
}

public List<Map<String, Object>> getComplaintHistory() {

    List<Complaint> complaints = complaintRepository.findAll();

    if (complaints.isEmpty()) {
        throw new IllegalArgumentException("No complaints found");
    }

    List<Map<String, Object>> history = new ArrayList<>();

    for (Complaint c : complaints) {
        Map<String, Object> record = new HashMap<>();
        record.put("complaintId", c.getComplaintId());
        record.put("complaintType", c.getComplaintType());
        record.put("submissionDate", c.getCreatedAt());
        record.put("status", c.getStatus());
        record.put("description", c.getDescription());

        history.add(record);
    }

    return history;
}


}
