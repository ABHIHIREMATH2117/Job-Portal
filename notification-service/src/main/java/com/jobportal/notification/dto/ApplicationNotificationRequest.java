package com.jobportal.notification.dto;

import lombok.Data;

@Data
public class ApplicationNotificationRequest {
    private Long userId;
    private String email;
    private String applicantName;
    private String jobTitle;
    private String companyName;
    private String status;
}
