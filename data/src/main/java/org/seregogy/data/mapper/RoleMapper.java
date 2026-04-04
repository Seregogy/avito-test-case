package org.seregogy.data.mapper;

import org.seregogy.model.enums.UserRole;
import org.seregogy.domain.entity.user.Role;

public class RoleMapper {
    public static UserRole toDb(Role role) {
        return switch (role) {
            case User -> UserRole.User;
            case Admin -> UserRole.Admin;
        };
    }

    public static Role toDomain(UserRole role) {
        return switch (role) {
            case User -> Role.User;
            case Admin -> Role.Admin;
        };
    }
}
