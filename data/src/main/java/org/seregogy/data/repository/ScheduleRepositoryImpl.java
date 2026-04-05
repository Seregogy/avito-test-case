package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.ScheduleMapper;
import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.ScheduleAlreadyExistsException;
import org.seregogy.domain.repository.ScheduleRepository;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.ROOMS;
import static org.seregogy.model.Tables.SCHEDULES;

@AllArgsConstructor
@Builder
public class ScheduleRepositoryImpl implements ScheduleRepository {
    public final DSLContext context;
    public final ScheduleMapper scheduleMapper;

    @Override
    public Schedule create(UUID roomId, List<Integer> daysOfWeek, LocalTime starTime, LocalTime endTime)
            throws RoomNotFoundException, ScheduleAlreadyExistsException {
        if (!context.fetchExists(ROOMS, ROOMS.ID.eq(roomId)))
            throw new RoomNotFoundException(roomId);

        return context.insertInto(SCHEDULES)
                .set(SCHEDULES.ROOM_ID, roomId)
                .set(SCHEDULES.DAYS_OF_WEEK, daysOfWeek.toArray(Integer[]::new))
                .set(SCHEDULES.START_TIME, starTime)
                .set(SCHEDULES.END_TIME, endTime)
                .returning()
                .fetchOne()
                .map(scheduleMapper);
    }
}
