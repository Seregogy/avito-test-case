package org.seregogy.data.service;

import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.service.ConferenceService;

public class ExternalConferenceLinkService implements ConferenceService {
    @Override
    public String generateLinkForSlot(Slot slot) {
        return String.format("https://seregogy-conference-service/room/%s", slot.getId().toString());
    }
}
