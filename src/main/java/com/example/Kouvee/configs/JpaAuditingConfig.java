package com.example.Kouvee.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditingConfig {
    @Bean
    public AuditorAware<String> auditorProvider() {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return () -> {
                try {
                    return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication().getName());
                }catch (Exception e){
                    return Optional.ofNullable("anonim");
                }
            };
//        if(authentication == null){
//            return () -> Optional.ofNullable("anonim");
//        }else {
//        }
    }
}
