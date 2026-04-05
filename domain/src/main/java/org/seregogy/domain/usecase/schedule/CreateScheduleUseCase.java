package org.seregogy.domain.usecase.schedule;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.ScheduleAlreadyExistsException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.repository.ScheduleRepository;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.util.UUID;

@AllArgsConstructor
public class CreateScheduleUseCase {
    private RequireRoleUseCase requireRole;
    private ScheduleRepository scheduleRepository;

    /**
     * Формирует слоты по предоставленному расписанию
     * @param roomId Идентификатор переговорки, для которой формируется расписание
     * @param schedule Расписание
     * @throws IllegalArgumentException Выбрасывается, если передано невалидное время
     * @throws RoomNotFoundException Переговорка с данным id не была найдена
     * @throws UserNotFoundException Пользователь с данным id не был найден
     * @throws ScheduleAlreadyExistsException Расписание для данной комнаты уже существует
     */
    public Schedule execute(UUID userId, UUID roomId, Schedule schedule)
            throws IllegalArgumentException, RoomNotFoundException, UserNotFoundException,
            ScheduleAlreadyExistsException, ContextualUnsupportedRoleException {

        requireRole.execute(userId, Role.Admin);

        if (schedule.getStartTime().isAfter(schedule.getEndTime()))
            throw new IllegalArgumentException("start time should be before end time");

        return scheduleRepository.create(
                roomId,
                schedule.getDaysOfWeek(),
                schedule.getStartTime(),
                schedule.getEndTime()
        );
    }
}
