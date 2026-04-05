package org.seregogy.domain.service;

import org.seregogy.domain.entity.slot.Slot;

public interface ConferenceService {
    String generateLinkForSlot(Slot slot);
}
