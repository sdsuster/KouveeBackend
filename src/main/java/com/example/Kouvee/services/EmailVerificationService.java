package com.example.Kouvee.services;

import com.example.Kouvee.models.email_verification.EmailVerification;
import com.example.Kouvee.models.email_verification.EmailVerificationResponse;
import com.example.Kouvee.models.user.User;

public interface EmailVerificationService {
    boolean verify(String token);
    EmailVerification generate(User user);
}
