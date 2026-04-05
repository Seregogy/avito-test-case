package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;

@Data
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class RegisterUserRequest {
    private String email;
    private String password;
    private Role role;

    public User toDomain() {
        return User.builder()
                .email(email)
                .role(role)
                .build();
    }
}
