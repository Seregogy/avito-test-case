package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

/**
 * Пользователь с данным id не найден
 */
@Builder
@AllArgsConstructor
@Getter
public class UserNotFoundException extends NotFoundElementByIdException {
    private final UUID userId;
}
