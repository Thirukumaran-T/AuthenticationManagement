package com.example.Authentication.Repositories;

import com.example.Authentication.Entities.OTP;
import com.example.Authentication.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OTPRepository extends JpaRepository<OTP, Long> {
    Optional<OTP> findTopByUserOrderByExpiresAtDesc(User user);
}
