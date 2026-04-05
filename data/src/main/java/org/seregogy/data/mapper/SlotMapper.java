package org.seregogy.data.mapper;

import lombok.AllArgsConstructor;
import org.jetbrains.annotations.Nullable;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.slot.Slot;

import static org.seregogy.model.Tables.SLOTS;

@AllArgsConstructor
public class SlotMapper implements RecordMapper<Record, Slot> {
    @Override
    public @Nullable Slot map(Record record) {
        return Slot.builder()
                .id(record.get(SLOTS.ID))
                .status(SlotStatusMapper.toDomain(record.get(SLOTS.STATUS)))
                .start(record.get(SLOTS.DATE)
                        .atTime(record.get(SLOTS.START_TIME)))
                .end(record.get(SLOTS.DATE)
                        .atTime(record.get(SLOTS.END_TIME)))
                .room(Room.builder()
                        .id(record.get(SLOTS.ROOM_ID))
                        .build())
                .build();
    }
}
