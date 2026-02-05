package com.jobportal.profile.dto;

import lombok.Data;

@Data
public class SkillDTO {
    private Long id;
    private String name;
    private String proficiencyLevel;
    private Integer yearsOfExperience;
}
