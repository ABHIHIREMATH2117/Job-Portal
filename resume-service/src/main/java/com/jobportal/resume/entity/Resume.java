package com.jobportal.resume.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
@Data
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String filePath;

    @Column(nullable = false)
    private String fileType; // PDF, DOCX

    private Long fileSize;

    private Boolean isDefault = false;

    @Column(name = "uploaded_date")
    private LocalDateTime uploadedDate;

    @Column(length = 5000)
    private String parsedText; // Extracted text content

    @Column(length = 2000)
    private String extractedSkills;

    @Column(length = 2000)
    private String extractedExperience;

    @Column(length = 1000)
    private String extractedEducation;

    @Column(length = 500)
    private String extractedContact;

    @PrePersist
    protected void onCreate() {
        uploadedDate = LocalDateTime.now();
    }
}
