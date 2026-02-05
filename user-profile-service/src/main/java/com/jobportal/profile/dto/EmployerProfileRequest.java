package com.jobportal.profile.dto;

import lombok.Data;

@Data
public class EmployerProfileRequest {
    private Long userId;
    private String companyName;
    private String companyDescription;
    private String industry;
    private String location;
    private String city;
    private String state;
    private String country;
    private String website;
    private String companySize;
    private Integer foundedYear;
    private String contactEmail;
    private String contactPhone;
}
