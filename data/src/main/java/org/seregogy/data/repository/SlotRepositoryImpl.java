package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.SlotMapper;
import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;
import org.seregogy.domain.repository.SlotRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.SLOTS;

@AllArgsConstructor
public class SlotRepositoryImpl implements SlotRepository {
    private final DSLContext context;
    private final SlotMapper slotMapper;

    @Override
    public Slot create(
            UUID roomId,
            LocalDateTime start,
            LocalDateTime end,
            Status status
    ) {
        return context.insertInto(SLOTS)
                .set(SLOTS.ROOM_ID, roomId)
                .set(SLOTS.START_TIME, start.toLocalTime())
                .set(SLOTS.END_TIME, end.toLocalTime())
                .set(SLOTS.DATE, start.toLocalDate())
                .returning()
                .fetchOne()
                .map(slotMapper);
    }

    @Override
    public Slot save(Slot slot) {
        return context.update(SLOTS)
                .set(SLOTS.ID, slot.getId())
                .set(SLOTS.DATE, slot.getStart().toLocalDate())
                .set(SLOTS.START_TIME, slot.getStart().toLocalTime())
                .set(SLOTS.END_TIME, slot.getEnd().toLocalTime())
                .set(SLOTS.ROOM_ID, slot.getRoom().getId())
                .returning()
                .fetchOne()
                .map(slotMapper);
    }

    @Override
    public Slot find(UUID id) throws SlotNotFoundException {
        return context.selectFrom(SLOTS)
                .where(SLOTS.ID.eq(id))
                .fetchOptional()
                .orElseThrow(() -> SlotNotFoundException.builder().build())
                .map(slotMapper);
    }

    @Override
    public List<Slot> getAll() {
        return context.selectFrom(SLOTS)
                .fetch()
                .map(slotMapper);
    }

    @Override
    public Boolean deleteIfExists(UUID id) {
        return context.deleteFrom(SLOTS)
                .where(SLOTS.ID.eq(id))
                .execute() > 0;
    }
}
