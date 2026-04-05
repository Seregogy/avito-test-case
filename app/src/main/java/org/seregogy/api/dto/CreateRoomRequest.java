package org.seregogy.api.dto;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.Room;
import org.seregogy.domain.entity.user.User;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Data
public class CreateRoomRequest {
    private String name;

    @Nullable
    private String description;

    @Nullable
    private Integer capacity;

    public Room toDomain(UUID creatorId) {
        return Room.builder()
                .name(name)
                .description(description)
                .capacity(capacity)
                .creator(User.builder()
                        .id(creatorId)
                        .build())
                .build();
    }
}
