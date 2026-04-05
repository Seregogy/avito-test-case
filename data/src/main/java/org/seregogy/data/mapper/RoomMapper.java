package org.seregogy.data.mapper;

import org.jetbrains.annotations.Nullable;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.user.User;

import static org.seregogy.model.Tables.ROOMS;

public class RoomMapper implements RecordMapper<Record, Room> {
    @Override
    public @Nullable Room map(Record record) {
        return Room.builder()
                .id(record.get(ROOMS.ID))
                .name(record.get(ROOMS.NAME))
                .description(record.get(ROOMS.DESCRIPTION))
                .capacity(record.get(ROOMS.CAPACITY))
                .creator(User.builder()
                        .id(record.get(ROOMS.CREATOR_ID))
                        .build())
                .build();
    }
}
