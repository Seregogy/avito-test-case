package org.seregogy.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.Schedule;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Data
public class CreateScheduleRequest {
    private UUID id;
    private UUID roomId;
    private List<Integer> daysOfWeek;

    @JsonFormat(pattern = "H:mm")
    private LocalTime startTime;

    @JsonFormat(pattern = "H:mm")
    private LocalTime endTime;

    public Schedule toDomain() {
        return Schedule.builder()
                .id(id)
                .room(Room.builder()
                        .id(roomId)
                        .build())
                .startTime(startTime)
                .endTime(endTime)
                .daysOfWeek(daysOfWeek)
                .build();
    }
}
