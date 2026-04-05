package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

/**
 * Слот занят
 */
@AllArgsConstructor
@Getter
public class SlotBusyException extends Exception {
    private final UUID slotId;
}
