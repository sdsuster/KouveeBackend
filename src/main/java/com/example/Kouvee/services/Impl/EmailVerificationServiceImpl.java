package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.email_verification.EmailVerification;
import com.example.Kouvee.models.email_verification.EmailVerificationResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.repositories.EmailVerificationRepository;
import com.example.Kouvee.repositories.UserRepository;
import com.example.Kouvee.services.EmailVerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EmailVerificationServiceImpl implements EmailVerificationService{

    @Autowired
    EmailVerificationRepository repository;

    @Autowired
    UserRepository userRepository;

    @Override
    @Transactional
    public boolean verify(String token) {
        EmailVerification v = repository.findByTokenAndDeletedAtIsNull(token);

        User user = userRepository.findByUsername(v.getUsername());
        if(v == null || user == null){
            return  false;
        }
        user.setVerified(true);
        v.setDeletedAt(new Date());
        return true;
    }

    @Override
    public EmailVerification generate(User user) {
        EmailVerification v = repository.findFirstByEmailAndDeletedAtIsNull(user.getEmail());

        if(v != null){
            v.setToken(UUID.randomUUID().toString());
            return repository.save(v);
        }
        return repository.save(EmailVerification.builder()
                .email(user.getEmail())
                .username(user.getUsername())
                .token(UUID.randomUUID().toString())
                .build());
    }
}
