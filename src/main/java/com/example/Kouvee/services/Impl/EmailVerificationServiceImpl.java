package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.email_verification.EmailVerification;
import com.example.Kouvee.models.email_verification.EmailVerificationResponse;
import com.example.Kouvee.services.EmailVerificationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class EmailVerificationServiceImpl implements EmailVerificationService{
    @Override
    public EmailVerificationResponse find(Long id) {
        return null;
    }

    @Override
    public EmailVerificationResponse delete(Long id) {
        return null;
    }

    @Override
    public EmailVerificationResponse store(EmailVerification obj) {
        return null;
    }

    @Override
    public EmailVerificationResponse update(Long id, EmailVerification obj) {
        return null;
    }

    @Override
    public List<EmailVerificationResponse> all() {
        return null;
    }

    @Override
    public List<EmailVerificationResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<EmailVerificationResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
