package org.seregogy.di;

import org.seregogy.data.service.ExternalConferenceLinkService;
import org.seregogy.domain.service.ConferenceService;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ServiceComponent {

    @Bean
    public ConferenceService conferenceService() {
        return new ExternalConferenceLinkService();
    }
}
