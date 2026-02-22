package com.example.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {

    /**
     * Provides the current auditor (username) for auditing fields like @CreatedBy / @LastModifiedBy
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            var authentication = org.springframework.security.core.context.SecurityContextHolder
                    .getContext()
                    .getAuthentication();

            if (authentication != null && authentication.isAuthenticated()) {
                return Optional.of(authentication.getName());
            }

            return Optional.of("SYSTEM"); // fallback user if no authentication
        };
    }
}