package com.example.Kouvee.models.email_verification;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailVerification extends BaseEntity<EmailVerificationResponse> {
    @Column(name = EmailVerificationConstant.EMAIL)
    private String email;

    @Column(name = EmailVerificationConstant.TOKEN)
    private String token;

    @Column(name = EmailVerificationConstant.USERNAME)
    private String username;

    @Override
    public EmailVerificationResponse toResponse() {
        return null;
    }
}
