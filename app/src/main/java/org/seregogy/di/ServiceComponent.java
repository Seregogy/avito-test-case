package org.seregogy.di;

import org.seregogy.data.service.ExternalConferenceLinkService;
import org.seregogy.domain.service.ConferenceService;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class ServiceComponent {

    @Bean
    public ConferenceService conferenceService() {
        return new ExternalConferenceLinkService();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
