package com.janseva.janseva.repository;

import com.janseva.janseva.model.ActivityLog;
import com.janseva.janseva.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findByComplaint(Complaint complaint);
}
