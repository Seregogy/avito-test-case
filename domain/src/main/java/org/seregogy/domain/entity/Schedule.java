package org.seregogy.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Builder(toBuilder = true)
public class Schedule {
    private UUID id;

    private Room room;

    private List<Integer> daysOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
}
