package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class NotFoundElementByIdException extends Exception {
    private final UUID id;
}
