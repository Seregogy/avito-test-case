package org.seregogy.domain.repository;

import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.ScheduleAlreadyExistsException;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface ScheduleRepository {
    Schedule create(
        UUID roomId,
        List<Integer> daysOfWeek,
        LocalTime starTime,
        LocalTime endTime
    ) throws RoomNotFoundException, ScheduleAlreadyExistsException;
}
