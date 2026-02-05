package com.jobportal.job.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class JobRequest {
    private Long employerId;
    private String title;
    private String description;
    private String requirements;
    private String responsibilities;
    private String location;
    private String city;
    private String state;
    private String country;
    private String jobType; // FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, REMOTE, FREELANCE
    private String experienceLevel; // ENTRY, MID, SENIOR, LEAD, EXECUTIVE
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String salaryCurrency;
    private String salaryPeriod; // HOURLY, MONTHLY, YEARLY
    private String category;
    private String industry;
    private String companyName;
    private Integer numberOfOpenings;
    private LocalDate expiryDate;
    private String skillsRequired;
    private String benefits;
    private Boolean remoteAllowed;
}
