package org.seregogy.domain.entity.exception;

public class SlotExpiredException extends RuntimeException {
    public SlotExpiredException(String message) {
        super(message);
    }
}
