package org.seregogy.api.controller;

import lombok.RequiredArgsConstructor;
import org.seregogy.api.dto.CreateScheduleRequest;
import org.seregogy.domain.entity.Schedule;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.RoomNotFoundException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.usecase.schedule.CreateScheduleUseCase;
import org.seregogy.jwt.AuthUser;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class SchedulesController {
    private final CreateScheduleUseCase createSchedule;

    @PostMapping("/rooms/{roomId}/schedule/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Schedule createSchedule(@AuthUser UUID userId, @PathVariable UUID roomId, @RequestBody CreateScheduleRequest request)
            throws UserNotFoundException, RoomNotFoundException, ContextualUnsupportedRoleException {
        return createSchedule.execute(userId, roomId, request.toDomain());
    }
}
