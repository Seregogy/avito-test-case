package org.seregogy.api.dto;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.Room;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Data
public class GetAllRoomsResponse {
    @Nullable
    private List<Room> rooms = List.of();
}
