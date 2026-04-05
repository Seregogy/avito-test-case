package org.seregogy.domain.usecase.schedule;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.ScheduleAlreadyExistsException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.repository.RoomRepository;
import org.seregogy.domain.repository.ScheduleRepository;
import org.seregogy.domain.repository.SlotRepository;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
public class CreateScheduleUseCase {
    private RequireRoleUseCase requireRole;
    private ScheduleRepository scheduleRepository;
    private RoomRepository roomRepository;
    private SlotRepository slotRepository;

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

        if (roomRepository.haveSchedule(roomId))
            throw new ScheduleAlreadyExistsException("Schedule already exists", roomId);

        LocalDate currentDay = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        List<Slot> slots = schedule.getDaysOfWeek().stream()
                .map(dayIndex ->
                        currentDay.plusDays(dayIndex - 1)
                )
                .flatMap(day -> {
                    ArrayList<Slot> slotsOnDay = new ArrayList<>();

                    LocalTime currentTime = schedule.getStartTime();

                    while (currentTime.isBefore(schedule.getEndTime())) {
                        slotsOnDay.add(
                                Slot.builder()
                                        .start(day.atTime(currentTime))
                                        .end(day.atTime(currentTime.plusMinutes(30)))
                                        .room(Room.builder()
                                                .id(schedule.getRoom().getId())
                                                .build())
                                        .status(Status.Free)
                                        .build()
                        );

                        currentTime = currentTime.plusMinutes(30);
                    }

                    return slotsOnDay.stream();
                })
                .toList();

        slotRepository.createSlots(slots);

        return scheduleRepository.create(
                roomId,
                schedule.getDaysOfWeek(),
                schedule.getStartTime(),
                schedule.getEndTime()
        );
    }
}
