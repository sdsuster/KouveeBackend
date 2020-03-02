package com.example.Kouvee.repositories;

import com.example.Kouvee.models.email_verification.EmailVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailVerificationRepository extends JpaRepository<EmailVerification, Long> {
}
