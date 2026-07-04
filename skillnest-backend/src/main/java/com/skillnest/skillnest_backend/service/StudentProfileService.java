package com.skillnest.skillnest_backend.service;

import com.skillnest.skillnest_backend.dto.request.StudentProfileRequest;
import com.skillnest.skillnest_backend.dto.response.StudentProfileResponse;

public interface StudentProfileService {

    StudentProfileResponse createProfile(StudentProfileRequest request);

    StudentProfileResponse getMyProfile();

    StudentProfileResponse updateProfile(StudentProfileRequest request);

    void deleteProfile(Long id);

}