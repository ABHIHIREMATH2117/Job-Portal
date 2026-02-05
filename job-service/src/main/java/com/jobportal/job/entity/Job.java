package com.jobportal.job.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long employerId;

    @Column(nullable = false)
    private String title;

    @Column(length = 5000, nullable = false)
    private String description;

    @Column(length = 3000)
    private String requirements;

    @Column(length = 3000)
    private String responsibilities;

    @Column(nullable = false)
    private String location;

    private String city;

    private String state;

    private String country;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType; // FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, REMOTE

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExperienceLevel experienceLevel; // ENTRY, MID, SENIOR, LEAD, EXECUTIVE

    private BigDecimal salaryMin;

    private BigDecimal salaryMax;

    private String salaryCurrency = "USD";

    @Enumerated(EnumType.STRING)
    private SalaryPeriod salaryPeriod; // HOURLY, MONTHLY, YEARLY

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status = JobStatus.ACTIVE; // ACTIVE, INACTIVE, CLOSED, DRAFT

    private String category;

    private String industry;

    private String companyName;

    private Integer numberOfOpenings = 1;

    @Column(nullable = false)
    private LocalDate postedDate;

    private LocalDate expiryDate;

    private String skillsRequired; // Comma-separated skills

    private String benefits;

    private Boolean remoteAllowed = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (postedDate == null) {
            postedDate = LocalDate.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum JobType {
        FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, REMOTE, FREELANCE
    }

    public enum ExperienceLevel {
        ENTRY, MID, SENIOR, LEAD, EXECUTIVE
    }

    public enum JobStatus {
        ACTIVE, INACTIVE, CLOSED, DRAFT
    }

    public enum SalaryPeriod {
        HOURLY, MONTHLY, YEARLY
    }
}
