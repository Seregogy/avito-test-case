package org.seregogy.data.mapper;

import org.jetbrains.annotations.Nullable;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.Schedule;

import java.util.Arrays;

import static org.seregogy.model.Tables.SCHEDULES;

public class ScheduleMapper implements RecordMapper<Record, Schedule> {
    @Override
    public @Nullable Schedule map(Record record) {
        return Schedule.builder()
                .id(record.get(SCHEDULES.ID))
                .daysOfWeek(Arrays.stream(record.get(SCHEDULES.DAYS_OF_WEEK))
                        .toList())
                .room(Room.builder()
                        .id(record.get(SCHEDULES.ROOM_ID))
                        .build())
                .startTime(record.get(SCHEDULES.START_TIME))
                .endTime(record.get(SCHEDULES.END_TIME))
                .build();
    }
}
