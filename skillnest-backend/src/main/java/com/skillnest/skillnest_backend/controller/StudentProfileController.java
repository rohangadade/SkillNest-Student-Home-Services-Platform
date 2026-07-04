package com.skillnest.skillnest_backend.controller;

import com.skillnest.skillnest_backend.dto.request.StudentProfileRequest;
import com.skillnest.skillnest_backend.dto.response.StudentProfileResponse;
import com.skillnest.skillnest_backend.service.StudentProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @PostMapping("/profile")
    public StudentProfileResponse createProfile(
            @Valid @RequestBody StudentProfileRequest request) {

        return studentProfileService.createProfile(request);
    }
    @GetMapping("/profile")
    public StudentProfileResponse getMyProfile() {

        return studentProfileService.getMyProfile();

    }
    @PutMapping("/profile")
    public StudentProfileResponse updateProfile(
            @Valid @RequestBody StudentProfileRequest request){

        return studentProfileService.updateProfile(request);

    }
    @DeleteMapping("/profile/{id}")
    public String deleteProfile(@PathVariable Long id){

        studentProfileService.deleteProfile(id);

        return "Profile Deleted Successfully";

    }
}