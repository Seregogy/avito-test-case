package org.seregogy.domain.repository;

import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.slot.Slot;

import java.util.List;
import java.util.UUID;

public interface SlotRepository {
    Slot save(Slot slot);

    Slot find(UUID id) throws SlotNotFoundException;
    List<Slot> getAll();

    Boolean deleteIfExists(UUID id);
}
