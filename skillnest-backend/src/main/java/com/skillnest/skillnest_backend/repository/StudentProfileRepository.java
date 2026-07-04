package com.skillnest.skillnest_backend.repository;

import com.skillnest.skillnest_backend.entity.StudentProfile;
import com.skillnest.skillnest_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByUser(User user);

    boolean existsByUser(User user);

}