package org.seregogy.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Builder
public class Room {
    private UUID id;
    private String name;

    @Nullable
    private String description;

    @Nullable
    private Integer capacity;
}
