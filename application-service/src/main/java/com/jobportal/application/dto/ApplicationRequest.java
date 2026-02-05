package com.jobportal.application.dto;

import lombok.Data;

@Data
public class ApplicationRequest {
    private Long jobId;
    private Long jobSeekerId;
    private Long resumeId;
    private String coverLetter;
    private String applicantName;
    private String applicantEmail;
    private String applicantPhone;
}
