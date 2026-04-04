package org.seregogy.domain.usecase.room;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.RoomRepository;
import org.seregogy.domain.repository.UserRepository;

import java.util.NoSuchElementException;
import java.util.UUID;

@AllArgsConstructor
public class CreateRoomUseCase {
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    /**
     * Создает новую комнату и привязывает к юзеру, который её создал
     * @return Id новой комнаты
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws UserNotFoundException Пользователь с данным id не был найден
     */
    public UUID execute(UUID userId, Room room)
            throws ContextualUnsupportedRoleException, UserNotFoundException {

        User user = userRepository.find(userId);
        if (!user.getRole().require(Role.Admin))
            throw ContextualUnsupportedRoleException.builder()
                    .expectedRole(Role.Admin)
                    .actualRole(user.getRole())
                    .build();

        Room savedRoom = roomRepository.save(room);
        UUID savedRoomId = savedRoom.getId();

        userRepository.addRoom(userId, savedRoomId);

        return savedRoomId;
    }
}
