package com.janseva.janseva.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "complaints")
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String location;

    @Enumerated(EnumType.STRING)
    private Status status = Status.OPEN;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnoreProperties({"complaints", "hibernateLazyInitializer"})
    private Category category;

    @ManyToOne
    @JoinColumn(name = "citizen_id")
    @JsonIgnoreProperties({"password", "complaints", "hibernateLazyInitializer"})
    private User citizen;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    @JsonIgnoreProperties({"password", "complaints", "hibernateLazyInitializer"})
    private User assignedTo;

    private String proofUrl;
    private LocalDateTime slaDeadline;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Status {
        OPEN, IN_PROGRESS, RESOLVED, REJECTED, ESCALATED
    }

    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }
}