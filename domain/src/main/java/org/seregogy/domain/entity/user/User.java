package org.seregogy.domain.entity.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Builder
public class User {
    private UUID id;
    private String email;
    private Role role;
    private LocalDate registerDate;
}
