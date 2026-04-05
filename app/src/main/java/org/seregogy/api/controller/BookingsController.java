package org.seregogy.api.controller;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.seregogy.api.dto.BookSlotRequest;
import org.seregogy.api.dto.BookSlotResponse;
import org.seregogy.api.dto.BookingsListResponse;
import org.seregogy.api.dto.UserBookingsListResponse;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.exception.*;
import org.seregogy.domain.usecase.booking.BookSlotUseCase;
import org.seregogy.domain.usecase.booking.CancelBookSlotUseCase;
import org.seregogy.domain.usecase.booking.GetAllBookingsUseCase;
import org.seregogy.domain.usecase.booking.GetUserBookingsUseCase;
import org.seregogy.jwt.AuthUser;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
public class BookingsController {
    private final BookSlotUseCase bookSlot;
    private final GetAllBookingsUseCase getAllBookings;
    private final GetUserBookingsUseCase getUserBookings;
    private final CancelBookSlotUseCase cancelBookSlot;

    @PostMapping("/bookings/create")
    @ResponseStatus(HttpStatus.CREATED)
    public BookSlotResponse bookSlot(@AuthUser UUID userId, @RequestBody BookSlotRequest request)
            throws UserNotFoundException, SlotNotFoundException, SlotBusyException, ContextualUnsupportedRoleException,
            SlotExpiredException {

        return new BookSlotResponse(
                BookSlotResponse.BookedSlot.fromDomain(
                        bookSlot.execute(userId, request.getSlotId(), request.getCreateConferenceLink())
                )
        );
    }

    @GetMapping("/bookings/list")
    public BookingsListResponse getBookings(
            @AuthUser UUID userId,

            @RequestParam(defaultValue = "1")
            @Min(value = 1, message = "Page must be at least 1")
            Integer page,

            @RequestParam(defaultValue = "25")
            @Min(value = 1, message = "Page size must be at least 1")
            @Max(value = 100, message = "Page size must be less than 100")
            Integer pageSize
    ) throws UserNotFoundException, ContextualUnsupportedRoleException {
        List<Booking> bookings = getAllBookings.execute(userId, pageSize, page);

        return new BookingsListResponse(
                bookings.stream()
                        .map(BookSlotResponse.BookedSlot::fromDomain)
                        .toList(),
                new BookingsListResponse.Pagination(page, pageSize, bookings.size())
        );
    }

    @GetMapping("/bookings/my")
    public UserBookingsListResponse getUserBookings(@AuthUser UUID userId)
            throws UserNotFoundException, ContextualUnsupportedRoleException {

        List<Booking> bookings = getUserBookings.execute(userId);

        return new UserBookingsListResponse(
                bookings.stream()
                        .map(BookSlotResponse.BookedSlot::fromDomain)
                        .toList()
        );
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public BookSlotResponse cancelUsersBooking(@AuthUser UUID userId, @PathVariable UUID bookingId)
            throws UserNotFoundException, ContextualUnsupportedRoleException, BookingNotFoundException, UnavailableResourceException {

        return new BookSlotResponse(
                BookSlotResponse.BookedSlot.fromDomain(
                        cancelBookSlot.execute(userId, bookingId)
                )
        );
    }
}
