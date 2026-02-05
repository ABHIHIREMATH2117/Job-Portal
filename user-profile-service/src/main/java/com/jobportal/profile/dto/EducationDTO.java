package com.jobportal.profile.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EducationDTO {
    private Long id;
    private String degree;
    private String institution;
    private String fieldOfStudy;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean currentlyStudying;
    private Double gpa;
    private String description;
}
