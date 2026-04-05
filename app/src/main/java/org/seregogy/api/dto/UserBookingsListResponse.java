package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
@Data
public class UserBookingsListResponse {
    List<BookSlotResponse.BookedSlot> bookings;
}
