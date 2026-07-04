package com.skillnest.skillnest_backend.service.impl;

import com.skillnest.skillnest_backend.dto.request.StudentProfileRequest;
import com.skillnest.skillnest_backend.dto.response.StudentProfileResponse;
import com.skillnest.skillnest_backend.entity.StudentProfile;
import com.skillnest.skillnest_backend.entity.User;
import com.skillnest.skillnest_backend.repository.StudentProfileRepository;
import com.skillnest.skillnest_backend.repository.UserRepository;
import com.skillnest.skillnest_backend.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final UserRepository userRepository;

    @Override
    public StudentProfileResponse createProfile(StudentProfileRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        if (studentProfileRepository.existsByUser(user)) {
            throw new RuntimeException("Profile Already Exists");
        }

        StudentProfile profile = StudentProfile.builder()
                .user(user)
                .collegeName(request.getCollegeName())
                .course(request.getCourse())
                .year(request.getYear())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .skills(request.getSkills())
                .experience(request.getExperience())
                .build();

        studentProfileRepository.save(profile);

        return StudentProfileResponse.builder()
                .id(profile.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .collegeName(profile.getCollegeName())
                .course(profile.getCourse())
                .year(profile.getYear())
                .gender(profile.getGender())
                .dateOfBirth(profile.getDateOfBirth())
                .address(profile.getAddress())
                .city(profile.getCity())
                .state(profile.getState())
                .pincode(profile.getPincode())
                .skills(profile.getSkills())
                .experience(profile.getExperience())
                .profileImage(profile.getProfileImage())
                .resume(profile.getResume())
                .build();
    }

    @Override
    public StudentProfileResponse getMyProfile() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile Not Found"));

        return StudentProfileResponse.builder()
                .id(profile.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .collegeName(profile.getCollegeName())
                .course(profile.getCourse())
                .year(profile.getYear())
                .gender(profile.getGender())
                .dateOfBirth(profile.getDateOfBirth())
                .address(profile.getAddress())
                .city(profile.getCity())
                .state(profile.getState())
                .pincode(profile.getPincode())
                .skills(profile.getSkills())
                .experience(profile.getExperience())
                .profileImage(profile.getProfileImage())
                .resume(profile.getResume())
                .build();
    }

    @Override
    public StudentProfileResponse updateProfile(StudentProfileRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile Not Found"));

        profile.setCollegeName(request.getCollegeName());
        profile.setCourse(request.getCourse());
        profile.setYear(request.getYear());
        profile.setGender(request.getGender());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setAddress(request.getAddress());
        profile.setCity(request.getCity());
        profile.setState(request.getState());
        profile.setPincode(request.getPincode());
        profile.setSkills(request.getSkills());
        profile.setExperience(request.getExperience());

        studentProfileRepository.save(profile);

        return StudentProfileResponse.builder()
                .id(profile.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .collegeName(profile.getCollegeName())
                .course(profile.getCourse())
                .year(profile.getYear())
                .gender(profile.getGender())
                .dateOfBirth(profile.getDateOfBirth())
                .address(profile.getAddress())
                .city(profile.getCity())
                .state(profile.getState())
                .pincode(profile.getPincode())
                .skills(profile.getSkills())
                .experience(profile.getExperience())
                .profileImage(profile.getProfileImage())
                .resume(profile.getResume())
                .build();
    }

    @Override
    public void deleteProfile(Long id) {

        studentProfileRepository.deleteById(id);

    }
}