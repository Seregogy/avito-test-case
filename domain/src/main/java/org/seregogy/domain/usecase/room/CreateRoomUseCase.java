package org.seregogy.domain.usecase.room;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.RoomRepository;
import org.seregogy.domain.repository.UserRepository;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.util.UUID;

@AllArgsConstructor
public class CreateRoomUseCase {
    private final RequireRoleUseCase requireRole;
    private final RoomRepository roomRepository;

    /**
     * Создает новую комнату и привязывает к юзеру, который её создал
     * @return Id новой комнаты
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws UserNotFoundException Пользователь с данным id не был найден
     */
    public UUID execute(UUID userId, Room room)
            throws ContextualUnsupportedRoleException, UserNotFoundException {

        requireRole.execute(userId, Role.Admin);

        return roomRepository.create(
                room.getName(),
                room.getCreator().getId(),
                room.getDescription(),
                room.getCapacity()
        ).getId();
    }
}
