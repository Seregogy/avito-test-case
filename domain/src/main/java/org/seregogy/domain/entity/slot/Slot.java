package org.seregogy.domain.entity.slot;

import lombok.Builder;
import org.seregogy.domain.entity.Room;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Slot {
    private UUID id;

    private Room room;
    private LocalDateTime start;
    private LocalDateTime end;

    private Status status;
}
