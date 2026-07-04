package com.skillnest.skillnest_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentProfileRequest {

    @NotBlank(message = "College Name is required")
    private String collegeName;

    @NotBlank(message = "Course is required")
    private String course;

    @NotNull(message = "Year is required")
    private Integer year;

    private String gender;

    private LocalDate dateOfBirth;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String skills;

    private String experience;

}