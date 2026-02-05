package com.jobportal.job.dto;

import lombok.Data;

@Data
public class JobSearchRequest {
    private String keyword; // Search in title, description, company
    private String location;
    private String city;
    private String state;
    private String jobType;
    private String experienceLevel;
    private String category;
    private String industry;
    private Boolean remoteOnly;
    private String skills; // Comma-separated skills to match
}
