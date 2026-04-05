package org.seregogy.domain.repository;

import org.jetbrains.annotations.Nullable;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.RoomNotFoundException;

import java.util.List;
import java.util.UUID;

public interface RoomRepository {
    Room create(
            String name,
            UUID userCreatorId,
            @Nullable String description,
            @Nullable Integer capacity
    );

    Room find(UUID id) throws RoomNotFoundException;
    List<Room> findAll();

    Boolean haveSchedule(UUID roomId);

    Boolean deleteIfExists(UUID id);
}
