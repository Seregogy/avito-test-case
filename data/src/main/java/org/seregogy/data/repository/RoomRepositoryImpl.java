package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.RoomMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.repository.RoomRepository;

import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.ROOMS;

@AllArgsConstructor
public class RoomRepositoryImpl implements RoomRepository {
    private final DSLContext context;
    private final RoomMapper roomMapper;

    @Override
    public Room save(Room room) {
        return context.insertInto(ROOMS)
                .set(ROOMS.ID, room.getId())
                .set(ROOMS.NAME, room.getName())
                .set(ROOMS.DESCRIPTION, room.getDescription())
                .set(ROOMS.CAPACITY, room.getCapacity())
                .returning()
                .fetchOne()
                .map(roomMapper);
    }

    @Override
    public Room find(UUID id) throws RoomNotFoundException {
        return context.selectFrom(ROOMS)
                .where(ROOMS.ID.eq(id))
                .fetchOptional()
                .orElseThrow(() -> RoomNotFoundException.builder().build())
                .map(roomMapper);
    }

    @Override
    public List<Room> findAll() {
        return context.selectFrom(ROOMS)
                .fetch()
                .map(roomMapper);
    }

    @Override
    public Boolean deleteIfExists(UUID id) {
        return context.deleteFrom(ROOMS)
                .where(ROOMS.ID.eq(id))
                .execute() > 0;
    }
}
