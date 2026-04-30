package com.janseva.janseva.service;

import com.janseva.janseva.dto.ComplaintRequest;
import com.janseva.janseva.model.*;
import com.janseva.janseva.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplaintService {
    private final ComplaintRepository complaintRepo;
    private final CategoryRepository categoryRepo;
    private final UserRepository userRepo;
    private final ActivityLogRepository logRepo;

    public Complaint createComplaint(ComplaintRequest req, String email) {
        User citizen = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        Category category = categoryRepo.findById(req.getCategoryId())
            .orElseThrow(() -> new RuntimeException("Category not found"));

        Complaint complaint = new Complaint();
        complaint.setTitle(req.getTitle());
        complaint.setDescription(req.getDescription());
        complaint.setLocation(req.getLocation());
        complaint.setCategory(category);
        complaint.setCitizen(citizen);
        complaint.setSlaDeadline(LocalDateTime.now().plusDays(7));
        complaint.setPriority(Complaint.Priority.MEDIUM);

        Complaint saved = complaintRepo.save(complaint);

        ActivityLog log = new ActivityLog();
        log.setComplaint(saved);
        log.setActionBy(citizen);
        log.setAction("CREATED");
        log.setNote("Complaint submitted");
        logRepo.save(log);

        return saved;
    }

    public List<Complaint> getMyComplaints(String email) {
        User citizen = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return complaintRepo.findByCitizen(citizen);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepo.findAll();
    }

    public Complaint updateStatus(Long id, String status, String email) {
        Complaint complaint = complaintRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Complaint not found"));
        User user = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

        complaint.setStatus(Complaint.Status.valueOf(status));
        complaint.setUpdatedAt(LocalDateTime.now());
        Complaint saved = complaintRepo.save(complaint);

        ActivityLog log = new ActivityLog();
        log.setComplaint(saved);
        log.setActionBy(user);
        log.setAction("STATUS_UPDATED to " + status);
        logRepo.save(log);

        return saved;
    }
}
