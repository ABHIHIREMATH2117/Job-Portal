package com.jobportal.application.client;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NotificationClient {

    @Value("${notification.service.url:http://localhost:8087}")
    private String notificationServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public void sendApplicationStatusNotification(Long userId, String email, String applicantName,
            String jobTitle, String companyName, String status) {
        try {
            NotificationRequest request = new NotificationRequest();
            request.setUserId(userId);
            request.setEmail(email);
            request.setApplicantName(applicantName);
            request.setJobTitle(jobTitle);
            request.setCompanyName(companyName);
            request.setStatus(status);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<NotificationRequest> entity = new HttpEntity<>(request, headers);

            String url = notificationServiceUrl + "/api/notifications/application-status";
            restTemplate.postForObject(url, entity, Object.class);

            log.info("Notification sent successfully to {} for status {}", email, status);
        } catch (Exception e) {
            log.error("Failed to send notification to " + email, e);
            // Don't throw - notifications should not break the main flow
        }
    }

    public String getUserEmail(Long userId) {
        try {
            String url = "http://localhost:8081/api/auth/user/" + userId;
            UserResponse user = restTemplate.getForObject(url, UserResponse.class);
            return user != null ? user.getEmail() : null;
        } catch (Exception e) {
            log.error("Failed to fetch user email for userId: " + userId, e);
            return null;
        }
    }

    @Data
    public static class NotificationRequest {
        private Long userId;
        private String email;
        private String applicantName;
        private String jobTitle;
        private String companyName;
        private String status;
    }

    @Data
    public static class UserResponse {
        private Long id;
        private String username;
        private String email;
        private String role;
    }
}
