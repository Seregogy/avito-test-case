package org.seregogy.domain.entity.booking;

import lombok.Builder;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.User;

import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Booking {
    private UUID id;

    private User user;
    private Slot slot;

    private Status status;

    @Nullable
    private String conferenceLink;

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Booking booking))
            return false;

        return slot == booking.slot &&
                user == booking.user &&
                status == booking.status;
    }
}
