package org.seregogy.domain.entity.slot;

import lombok.Builder;
import org.seregogy.domain.entity.Room;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Builder(toBuilder = true)
public class Slot {
    private UUID id;

    private Room room;
    private LocalDate date;
    private LocalTime time;

    private Status status;
}
