package org.seregogy.domain.entity;

import lombok.Builder;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Room {
    private UUID id = UUID.randomUUID();
    private String name;

    @Nullable
    private String description;

    @Nullable
    private Integer capacity;
}
