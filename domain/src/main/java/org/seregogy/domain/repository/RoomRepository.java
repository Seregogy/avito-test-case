package org.seregogy.domain.repository;

import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.RoomNotFoundException;

import java.util.List;
import java.util.UUID;

public interface RoomRepository {
    Room save(Room room);

    Room find(UUID id) throws RoomNotFoundException;
    List<Room> findAll();

    Boolean deleteIfExists(UUID id);
}
