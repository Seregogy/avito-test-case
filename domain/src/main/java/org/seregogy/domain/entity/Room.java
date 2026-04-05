package org.seregogy.domain.entity;

import lombok.Builder;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.seregogy.domain.entity.user.User;

import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Room {
    private UUID id = UUID.randomUUID();
    private String name;

    private User creator;

    @Nullable
    private String description;

    @Nullable
    private Integer capacity;
}
