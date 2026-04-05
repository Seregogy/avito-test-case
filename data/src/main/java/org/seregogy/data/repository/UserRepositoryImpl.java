package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.RoleMapper;
import org.seregogy.data.mapper.RoomMapper;
import org.seregogy.data.mapper.SlotMapper;
import org.seregogy.data.mapper.UserMapper;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.UserRepository;

import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.*;

@AllArgsConstructor
@Builder
public class UserRepositoryImpl implements UserRepository {
    private final DSLContext context;
    private final UserMapper userMapper;
    private final RoomMapper roomMapper;
    private final SlotMapper slotMapper;

    @Override
    public User create(String email, Role role, String passwordHash) {
        return context.insertInto(USERS)
                .set(USERS.EMAIL, email)
                .set(USERS.ROLE, RoleMapper.toDb(role))
                .set(USERS.PASSWORD, passwordHash)
                .returning()
                .fetchOne()
                .map(userMapper);
    }

    @Override
    public User save(User user) {
        return context.insertInto(USERS)
                .set(USERS.ID, user.getId())
                .set(USERS.EMAIL, user.getEmail())
                .set(USERS.ROLE, RoleMapper.toDb(user.getRole()))
                .returning()
                .fetchOne()
                .map(userMapper);
    }

    @Override
    public User find(UUID id) throws UserNotFoundException {
        return context.selectFrom(USERS)
                .where(USERS.ID.eq(id))
                .fetchOptional()
                .orElseThrow(() -> UserNotFoundException.builder().build())
                .map(userMapper);
    }

    @Override
    public User findByEmail(String email) throws UserNotFoundException {
        return context.selectFrom(USERS)
                .where(USERS.EMAIL.eq(email))
                .fetchOptional()
                .orElseThrow(() -> UserNotFoundException.builder().build())
                .map(userMapper);
    }

    @Override
    public void addRoom(UUID userId, UUID roomId) throws UserNotFoundException {
        if (!context.fetchExists(USERS, USERS.ID.eq(userId)))
            throw UserNotFoundException.builder()
                    .build();

        context.update(ROOMS)
                .set(ROOMS.CREATOR_ID, userId)
                .where(ROOMS.ID.eq(roomId))
                .execute();
    }

    @Override
    public List<Room> getRooms(UUID userId) {
        return context.selectFrom(ROOMS)
                .where(ROOMS.CREATOR_ID.eq(userId))
                .fetch()
                .map(roomMapper);
    }

    @Override
    public String getPasswordHashed(String email) throws UserNotFoundException {
        return context.select(USERS.PASSWORD)
                .from(USERS)
                .where(USERS.EMAIL.eq(email))
                .fetchOne()
                .map(it -> it.get(USERS.PASSWORD));
    }

    @Override
    public List<Slot> getBookedSlots(UUID userId) {
        return context.select(SLOTS.fields())
                .from(BOOKINGS)
                .innerJoin(SLOTS).on(BOOKINGS.SLOT_ID.eq(SLOTS.ID))
                .where(BOOKINGS.USER_ID.eq(userId))
                .fetch()
                .map(record -> record.into(SLOTS).map(slotMapper));
    }

    @Override
    public Boolean deleteIfExists(UUID id) {
        return context.deleteFrom(USERS)
                .where(USERS.ID.eq(id))
                .execute() > 0;
    }
}
