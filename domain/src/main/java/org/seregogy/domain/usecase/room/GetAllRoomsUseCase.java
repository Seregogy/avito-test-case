package org.seregogy.domain.usecase.room;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.repository.RoomRepository;

import java.util.List;

@AllArgsConstructor
public class GetAllRoomsUseCase {
    private final RoomRepository roomRepository;

    /**
     * @return Возвращает все переговорки
     */
    public List<Room> execute() {
        return roomRepository.findAll();
    }
}
