package org.seregogy.api.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.seregogy.api.dto.GetSlotsListResponse;
import org.seregogy.domain.usecase.slot.GetAllAvailableSlotsUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
public class SlotsControllerHandler {
    private final GetAllAvailableSlotsUseCase getAllAvailableSlots;

    @GetMapping("/rooms/{roomId}/slots/list")
    public GetSlotsListResponse getSlotsListResponse(@PathVariable UUID roomId, @RequestParam LocalDate date) {
        log.info("AAAAAAAAAAAAAAAA {}", date.toString());
        return new GetSlotsListResponse(getAllAvailableSlots.execute(roomId, date));
    }
}
