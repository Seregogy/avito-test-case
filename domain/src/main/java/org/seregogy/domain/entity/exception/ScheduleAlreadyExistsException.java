package org.seregogy.domain.entity.exception;

import lombok.Getter;

import java.util.UUID;

/**
 * Расписание уже существует для данный комнаты
 */
@Getter
public class ScheduleAlreadyExistsException extends RuntimeException {
    private final UUID roomId;

    public ScheduleAlreadyExistsException(String message, UUID roomId) {
        super(message);

        this.roomId = roomId;
    }
}
