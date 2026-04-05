package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.jetbrains.annotations.Nullable;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.RoomMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.repository.RoomRepository;

import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.ROOMS;
import static org.seregogy.model.Tables.SCHEDULES;

@AllArgsConstructor
@Builder
public class RoomRepositoryImpl implements RoomRepository {
    private final DSLContext context;
    private final RoomMapper roomMapper;

    @Override
    public Room create(String name, UUID userCreatorId, @Nullable String description, @Nullable Integer capacity) {
        return context.insertInto(ROOMS)
                .set(ROOMS.NAME, name)
                .set(ROOMS.CREATOR_ID, userCreatorId)
                .set(ROOMS.DESCRIPTION, description)
                .set(ROOMS.CAPACITY, capacity)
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
    public Boolean haveSchedule(UUID roomId) {
        return !context.selectFrom(SCHEDULES)
                .where(SCHEDULES.ROOM_ID.eq(roomId))
                .fetch().isEmpty();
    }

    @Override
    public Boolean deleteIfExists(UUID id) {
        return context.deleteFrom(ROOMS)
                .where(ROOMS.ID.eq(id))
                .execute() > 0;
    }
}
