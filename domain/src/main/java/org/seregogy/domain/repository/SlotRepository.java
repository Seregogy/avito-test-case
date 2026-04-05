package org.seregogy.domain.repository;

import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface SlotRepository {
    Slot create(
            UUID roomId,
            LocalDateTime start,
            LocalDateTime end,
            Status status
    );

    void createSlots(
        List<Slot> slots
    );

    Slot save(Slot slot);

    Slot find(UUID id) throws SlotNotFoundException;
    List<Slot> getAllAvailable(UUID roomId);

    Boolean deleteIfExists(UUID id);
}
