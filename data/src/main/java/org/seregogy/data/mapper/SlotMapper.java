package org.seregogy.data.mapper;

import lombok.AllArgsConstructor;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.slot.Slot;

import static org.seregogy.model.Tables.SLOTS;

@AllArgsConstructor
public class SlotMapper implements RecordMapper<Record, Slot> {
    private final Room room;

    @Override
    public Slot map(Record record) {
        return Slot.builder()
                .id(record.get(SLOTS.ID))
                .status(SlotStatusMapper.toDomain(record.get(SLOTS.STATUS)))
                .date(record.get(SLOTS.DATE))
                .time(record.get(SLOTS.START_TIME))
                .room(room)
                .build();
    }
}
