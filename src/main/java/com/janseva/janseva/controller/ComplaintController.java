package com.janseva.janseva.controller;

import com.janseva.janseva.dto.ComplaintRequest;
import com.janseva.janseva.model.Complaint;
import com.janseva.janseva.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplaintController {
    private final ComplaintService complaintService;

    @PostMapping
    public ResponseEntity<Complaint> create(@RequestBody ComplaintRequest req,
                                             @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(complaintService.createComplaint(req, userDetails.getUsername()));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Complaint>> myComplaints(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(complaintService.getMyComplaints(userDetails.getUsername()));
    }

    @GetMapping
    public ResponseEntity<List<Complaint>> all() {
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Complaint> updateStatus(@PathVariable Long id,
                                                   @RequestParam String status,
                                                   @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(complaintService.updateStatus(id, status, userDetails.getUsername()));
    }
}
