package org.seregogy.domain.usecase.slot;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.SlotAlreadyExistException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;
import org.seregogy.domain.repository.RoomRepository;
import org.seregogy.domain.repository.SlotRepository;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class CreateScheduleUseCase {
    private RoomRepository roomRepository;
    private SlotRepository slotRepository;

    /**
     * Формирует слоты по предоставленному расписанию
     * @param roomId Идентификатор переговорки, для которой формируется расписание
     * @param schedule Расписание
     * @throws IllegalArgumentException Выбрасывается, если передано невалидное время
     * @throws RoomNotFoundException Переговорка с данным id не была найдена
     */
    public List<Slot> execute(UUID roomId, List<Schedule> schedule)
            throws IllegalArgumentException, RoomNotFoundException {

        if (!schedule.stream().allMatch(item ->
                item.getStartTime().isBefore(item.getEndTime())
        )) throw new IllegalArgumentException("start time should be before the end time");

        Room room = roomRepository.find(roomId);

        ArrayList<Slot> result = new ArrayList<>();

        schedule.forEach(day -> {
            LocalTime currentTime = day.getStartTime();
            LocalTime endTime = day.getEndTime();

            while (currentTime.isBefore(endTime)) {
                Slot slot = Slot.builder()
                        .room(room)
                        .date(day.getDate())
                        .time(currentTime)
                        .status(Status.Free)
                        .build();

                slotRepository.save(slot);
                result.add(slot);

                currentTime = currentTime.plusMinutes(30);
            }
        });

        return result;
    }
}
