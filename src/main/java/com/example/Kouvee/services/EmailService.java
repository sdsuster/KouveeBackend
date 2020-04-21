package com.example.Kouvee.services;

import com.example.Kouvee.models.email_verification.EmailVerification;

public interface EmailService {
    void sendEmailVerification(EmailVerification emailVerification);
}
