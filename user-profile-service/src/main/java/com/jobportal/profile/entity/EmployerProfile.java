package com.jobportal.profile.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "employer_profiles")
@Data
public class EmployerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long userId;

    @Column(nullable = false)
    private String companyName;

    @Column(length = 2000)
    private String companyDescription;

    private String industry;

    private String location;

    private String city;

    private String state;

    private String country;

    private String website;

    private String companyLogo;

    private String companySize; // e.g., "1-10", "11-50", "51-200", etc.

    private Integer foundedYear;

    private String contactEmail;

    private String contactPhone;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
