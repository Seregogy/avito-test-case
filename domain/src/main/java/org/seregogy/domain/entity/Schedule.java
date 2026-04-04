package org.seregogy.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@Getter
@Builder(toBuilder = true)
public class Schedule {
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
}
