package org.seregogy.data.mapper;

import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.Room;

import static org.seregogy.model.Tables.ROOMS;

public class RoomMapper implements RecordMapper<Record, Room> {
    @Override
    public Room map(Record record) {
        return Room.builder()
                .id(record.get(ROOMS.ID))
                .name(record.get(ROOMS.NAME))
                .capacity(record.get(ROOMS.CAPACITY))
                .build();
    }
}
