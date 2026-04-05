package org.seregogy.domain.repository;

import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface UserRepository {
    User create(String email, Role role, String encodedPassword);

    Object save(User user);

    User find(UUID id) throws UserNotFoundException;
    User findByEmail(String email) throws UserNotFoundException;

    void addRoom(UUID userId, UUID roomId) throws UserNotFoundException;
    List<Room> getRooms(UUID userId);
    String getPasswordHashed(String email) throws UserNotFoundException;

    List<Slot> getBookedSlots(UUID userId);

    Boolean deleteIfExists(UUID id);
}
