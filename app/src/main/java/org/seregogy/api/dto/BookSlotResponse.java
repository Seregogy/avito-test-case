package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.booking.Status;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Data
public class BookSlotResponse {
    private BookedSlot booking;

    @Data
    @Getter
    @AllArgsConstructor
    public static class BookedSlot {
        private UUID id;
        private UUID slotId;
        private UUID userId;
        private Status status;
        private String conferenceLink;

        public static BookedSlot fromDomain(Booking booking) {
            return new BookedSlot(
                    booking.getId(),
                    booking.getSlot().getId(),
                    booking.getUser().getId(),
                    booking.getStatus(),
                    booking.getConferenceLink()
            );
        }
    }
}
