package com.example.Kouvee.repositories;

import com.example.Kouvee.models.email_verification.EmailVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailVerificationRepository extends SoftDeleteRepository<EmailVerification, Long> {
    EmailVerification findByTokenAndDeletedAtIsNull(String token);
    EmailVerification findFirstByEmailAndDeletedAtIsNull(String email);
}
