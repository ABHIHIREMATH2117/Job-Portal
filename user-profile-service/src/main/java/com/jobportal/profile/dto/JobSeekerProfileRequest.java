package com.jobportal.profile.dto;

import lombok.Data;
import java.util.List;

@Data
public class JobSeekerProfileRequest {
    private Long userId;
    private String firstName;
    private String lastName;
    private String phone;
    private String location;
    private String city;
    private String state;
    private String country;
    private String bio;
    private Integer yearsOfExperience;
    private List<SkillDTO> skills;
    private List<ExperienceDTO> experiences;
    private List<EducationDTO> educations;
}
