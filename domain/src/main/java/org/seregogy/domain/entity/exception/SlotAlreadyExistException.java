package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

/**
 * Слоты уже существует
 */
@AllArgsConstructor
@Getter
public class SlotAlreadyExistException extends Exception {
    private final UUID slotId;
}
