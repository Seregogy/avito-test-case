package org.seregogy.api.controller;

import org.seregogy.api.dto.ErrorResponse;
import org.seregogy.domain.entity.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserNotFound(UserNotFoundException e) {
        return new ErrorResponse("USER_NOT_FOUND", e.getMessage());
    }

    @ExceptionHandler(RoomNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleRoomNotFound(RoomNotFoundException e) {
        return new ErrorResponse("ROOM_NOT_FOUND", e.getMessage());
    }

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleBookingNotFound(BookingNotFoundException e) {
        return new ErrorResponse("BOOKING_NOT_FOUND", e.getMessage());
    }

    @ExceptionHandler(SlotNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleSlotNotFound(SlotNotFoundException e) {
        return new ErrorResponse("SLOT_NOT_FOUND", e.getMessage());
    }

    @ExceptionHandler(ContextualUnsupportedRoleException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse handleUnsupportedRole(ContextualUnsupportedRoleException e) {
        return new ErrorResponse("INVALID_ROLE", e.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleInvalidCreds(InvalidCredentialsException e) {
        return new ErrorResponse("INVALID_CREDENTIALS", e.getMessage());
    }

    @ExceptionHandler(ScheduleAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleScheduleAlreadyExists(ScheduleAlreadyExistsException e) {
        return new ErrorResponse("SCHEDULE_ALREADY_EXISTS", e.getMessage());
    }

    @ExceptionHandler(SlotExpiredException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleSlotExpiredExists(SlotExpiredException e) {
        return new ErrorResponse("SLOT_HAS_EXPIRED", e.getMessage());
    }

    @ExceptionHandler(SlotBusyException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleSlotBusy(SlotBusyException e) {
        return new ErrorResponse("SLOT_BUSY", e.getMessage());
    }

    @ExceptionHandler(UnavailableResourceException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse handleUnavailableResource(UnavailableResourceException e) {
        return new ErrorResponse("UNAVAILABLE_RESOURCE", e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handlerException(Exception e) {
        return new ErrorResponse("INTERNAL_ERROR", e.getMessage());
    }
}
