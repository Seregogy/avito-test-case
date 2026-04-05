package org.seregogy.api.controller;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.seregogy.api.dto.CreateRoomRequest;
import org.seregogy.api.dto.ErrorResponse;
import org.seregogy.api.dto.GetAllRoomsResponse;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.usecase.room.CreateRoomUseCase;
import org.seregogy.domain.usecase.room.GetAllRoomsUseCase;
import org.seregogy.jwt.AuthUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomsController {
    private final GetAllRoomsUseCase getAllRooms;
    private final CreateRoomUseCase createRoom;

    @GetMapping(path = "/list", produces = MediaType.APPLICATION_JSON_VALUE)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public GetAllRoomsResponse getRooms() {
        List<Room> rooms = getAllRooms.execute();
        log.info("Debug info: {}", rooms);

        return new GetAllRoomsResponse(rooms);
    }

    @PostMapping("/create")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Room createRoom(@AuthUser UUID userId, @RequestBody CreateRoomRequest createRoomRequest)
            throws UserNotFoundException, ContextualUnsupportedRoleException {

        return createRoom.execute(userId, createRoomRequest.toDomain(userId));
    }
}
