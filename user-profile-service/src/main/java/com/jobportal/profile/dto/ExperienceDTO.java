package com.jobportal.profile.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ExperienceDTO {
    private Long id;
    private String jobTitle;
    private String company;
    private String location;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean currentlyWorking;
    private String description;
}
