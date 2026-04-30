package com.janseva.janseva.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.CITIZEN;

    private int trustScore = 100;

    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Role {
        CITIZEN, AUTHORITY, ADMIN
    }
}
