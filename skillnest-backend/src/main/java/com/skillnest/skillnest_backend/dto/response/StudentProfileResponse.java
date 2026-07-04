package com.skillnest.skillnest_backend.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class StudentProfileResponse {

    private Long id;

    private String fullName;

    private String email;

    private String mobile;

    private String collegeName;

    private String course;

    private Integer year;

    private String gender;

    private LocalDate dateOfBirth;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String skills;

    private String experience;

    private String profileImage;

    private String resume;

}