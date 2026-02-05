package com.jobportal.notification.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String email;
    private String subject;
    @Column(length = 2000)
    private String message;
    @Enumerated(EnumType.STRING)
    private NotificationType type; // EMAIL, SMS, IN_APP
    @Enumerated(EnumType.STRING)
    private NotificationStatus status; // PENDING, SENT, FAILED
    private LocalDateTime sentDate;

    @PrePersist
    protected void onCreate() {
        sentDate = LocalDateTime.now();
    }

    public enum NotificationType {
        EMAIL, SMS, IN_APP
    }

    public enum NotificationStatus {
        PENDING, SENT, FAILED
    }
}
