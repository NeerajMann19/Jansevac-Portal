package com.janseva.janseva.repository;

import com.janseva.janseva.model.Complaint;
import com.janseva.janseva.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByCitizen(User citizen);
    List<Complaint> findByStatus(Complaint.Status status);
}
